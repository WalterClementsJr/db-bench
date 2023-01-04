CREATE TABLE IF NOT EXISTS public.department
(
    id serial PRIMARY KEY NOT NULL,
    code character varying NOT NULL,,
    code character varying NOT NULL,
    name character varying NOT NULL,
    abbreviation character varying,
    url character varying,
    jurisdiction_code character varying(5),
    tags character varying,
    description character varying,
    CONSTRAINT department_pkey PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS public.employee
(
    id serial PRIMARY KEY NOT NULL,
    first_name character varying NOT NULL,
    last_name character varying NOT NULL,
    email character varying,
    uuid UUID,
    birthdate timestamp,
    dept_id integer NOT NULL,
    constraint FK_DEPT FOREIGN KEY (dept_id) references department (id)
);
