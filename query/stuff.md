COPY department(code, name, abbreviation, description, url, jurisdiction_code, tags) FROM 'dept.csv' WITH (FORMAT csv, HEADER true);

COPY employee(first_name, last_name, email, uuid, birthdate, dept_id) FROM 'emp.csv' WITH (FORMAT csv, HEADER true);
