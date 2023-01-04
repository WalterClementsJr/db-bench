
Generating data and insert individual SQL insert queries:

- 100k: 1m41s
- 200k: 3m14s
- 500k: 8m
- 1mil: 16m

# Java insert queries

- 1 millions records:

batch size

    + 1k: 16s  
    + 10k: 14.7s  
    + 100k: 14.5s  

without batch:

    + [90s, 91s]
    + commit after every insert: 664s (11m4s)

- 5 millions records

  batch size

         100k = [74s, 72s]

without batch:
+

# Postgres \COPY

## Without index
- 1 million records: [8s]
- 5 million records: [43s]

## With index on first_name
- 1 million records: [20s]

- 5 million records: [99s, 96s]



- search without index Gather  (cost=1000.00..89443.89 rows=1854 width=21) (actual time=1.636..418.605 rows=1855
  loops=1)
  Workers Planned: 2 Workers Launched: 2 Buffers: shared hit=13680 read=47995 ->  Parallel Seq Scan on "EMPLOYEE"  (
  cost=0.00..88258.49 rows=772 width=21) (actual time=0.387..335.628 rows=618 loops=3)"
  Filter: ((first_name)::text = 'Johnny'::text)
  Rows Removed by Filter: 1699382 Buffers: shared hit=13680 read=47995 Planning Time: 0.078 ms Execution Time: 418.788
  ms

- with index
  "Bitmap Heap Scan on "EMPLOYEE"  (cost=498.06..48299.70 rows=25500 width=21) (actual time=0.479..2.325 rows=1855
  loops=1)"
  Recheck Cond: (lower((first_name)::text) = 'johnny'::text)
  Heap Blocks: exact=1828 Buffers: shared hit=1833 read=3 ->  Bitmap Index Scan on employee_first_name_index  (
  cost=0.00..491.68 rows=25500 width=0) (actual time=0.301..0.301 rows=1855 loops=1)
  Index Cond: (lower((first_name)::text) = 'johnny'::text)
  Buffers: shared hit=8 Planning Time: 0.098 ms Execution Time: 2.412 ms

Gather  (cost=1000.00..89422.80 rows=1853 width=21) (actual time=1.541..423.984 rows=1855 loops=1)
Workers Planned: 2 Workers Launched: 2 Buffers: shared hit=13670 read=48005 ->  Parallel Seq Scan on ""EMPLOYEE""  (
cost=0.00..88237.50 rows=772 width=21) (actual time=0.584..354.514 rows=618 loops=3)"
Filter: ((first_name)::text = 'Johnny'::text)
Rows Removed by Filter: 1699382 Buffers: shared hit=13670 read=48005 Planning Time: 0.082 ms Execution Time: 424.181 ms



# Java get from db

## Hand mapping
- 3.000.000 records: 13s - 15s (must be the extra foreign column)
- 5.000.000 records: 10s - 11s

## Hibernate
- 5.000.000 records

  ### (use criteria):
  1. first call 40s, subsequent calls [29.2s, 27.1s, 27.1s, 28.5s]
  2. first call 31.4s, subsequent calls [27s, 27.6s, 28s, 27.7s]

  ### (use hql select from):
  1. 1st call 52.6s, subsequent calls [31.8s, 35.2s, 30.2s, 30s]
  2. 1st call 34.7s, subsequent calls [31s, 30.6s, 31.2s, 29s]
  


