select count(*)
from "EMPLOYEE";

explain analyze
select *
from "EMPLOYEE" offset 1000000 limit 10;

explain analyze
select *
from "EMPLOYEE"
where id > 1000000 limit 10;


TRUNCATE public."EMPLOYEE" RESTART IDENTITY CASCADE;