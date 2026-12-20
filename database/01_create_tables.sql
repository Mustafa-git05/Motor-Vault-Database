-- CMP 320 Project Stage 2 - MotorVault: tables, constraints and triggers

drop table works_on cascade constraints;
drop table sale cascade constraints;
drop table test_drives cascade constraints;
drop table service_record cascade constraints;
drop table vehicle_feature cascade constraints;
drop table vehicle cascade constraints;
drop table manufacturer cascade constraints;
drop table customer_phone_no cascade constraints;
drop table customer cascade constraints;
drop table branch_phone_no cascade constraints;
drop table employee cascade constraints;
drop table branch cascade constraints;

create table branch (
    branch_id number(3) constraint branch_branch_id_pk primary key,
    branch_name varchar2(30) constraint branch_branch_name_nn not null,
    opening_date date constraint branch_opening_date_nn not null,
    street varchar2(50) constraint branch_street_nn not null,
    city varchar2(20) constraint branch_city_nn not null,
    emirate varchar2(15) constraint branch_emirate_nn not null,
    mgr_id number(5),
    constraint branch_branch_name_uk unique (branch_name),
    constraint branch_mgr_id_uk unique (mgr_id),
    constraint branch_emirate_ck check (emirate in ('ABU DHABI', 'DUBAI', 'SHARJAH', 'AJMAN', 'UMM AL QUWAIN', 'RAS AL KHAIMAH', 'FUJAIRAH'))
);

create table employee (
    emp_id number(5) constraint employee_emp_id_pk primary key,
    first_name varchar2(20) constraint employee_first_name_nn not null,
    last_name varchar2(20) constraint employee_last_name_nn not null,
    position varchar2(12) constraint employee_position_nn not null,
    salary number(8,2) constraint employee_salary_nn not null,
    hire_date date constraint employee_hire_date_nn not null,
    branch_id number(3) constraint employee_branch_id_nn not null,
    super_id number(5),
    constraint employee_branch_id_fk foreign key (branch_id) references branch(branch_id),
    constraint employee_super_id_fk foreign key (super_id) references employee(emp_id),
    constraint employee_salary_ck check (salary > 0),
    constraint employee_position_ck check (position in ('SALES', 'TECHNICIAN', 'MANAGER', 'RECEPTIONIST', 'ADMIN')),
    constraint employee_super_id_ck check (super_id <> emp_id)
);

alter table branch add constraint branch_mgr_id_fk foreign key (mgr_id) references employee(emp_id);

create table branch_phone_no (
    branch_id number(3),
    branch_phone_no varchar2(16) constraint branch_phone_no_nn not null,
    constraint branch_phone_no_pk primary key (branch_id, branch_phone_no),
    constraint branch_phone_no_branch_id_fk foreign key (branch_id) references branch(branch_id),
    constraint branch_phone_no_ck check (regexp_like(branch_phone_no, '^\+?[0-9]{7,15}$'))
);

create table manufacturer (
    manufacturer_id number(3) constraint manufacturer_id_pk primary key,
    name varchar2(30) constraint manufacturer_name_nn not null,
    country varchar2(30) constraint manufacturer_country_nn not null,
    constraint manufacturer_name_uk unique (name)
);

create table vehicle (
    vin char(17) constraint vehicle_vin_pk primary key,
    mileage number(7) default 0,
    model varchar2(30) constraint vehicle_model_nn not null,
    year number(4) constraint vehicle_year_nn not null,
    condition varchar2(9) constraint vehicle_condition_nn not null,
    color varchar2(15) constraint vehicle_color_nn not null,
    price number(10,2) constraint vehicle_price_nn not null,
    branch_id number(3) constraint vehicle_branch_id_nn not null,
    manufacturer_id number(3) constraint vehicle_manufacturer_id_nn not null,
    constraint vehicle_branch_id_fk foreign key (branch_id) references branch(branch_id),
    constraint vehicle_manufacturer_id_fk foreign key (manufacturer_id) references manufacturer(manufacturer_id),
    constraint vehicle_vin_ck check (length(vin) = 17 and regexp_like(vin, '^[A-Z0-9]{17}$', 'c')),
    constraint vehicle_mileage_ck check (mileage >= 0),
    constraint vehicle_price_ck check (price > 0),
    constraint vehicle_condition_ck check (condition in ('NEW', 'USED', 'CERTIFIED')),
    constraint vehicle_year_ck check (year >= 1900)
);

create table vehicle_feature (
    vin char(17),
    feature varchar2(30) constraint vehicle_feature_feature_nn not null,
    constraint vehicle_feature_pk primary key (vin, feature),
    constraint vehicle_feature_vin_fk foreign key (vin) references vehicle(vin)
);

create table service_record (
    service_no number(3),
    vin char(17),
    service_date date constraint service_record_date_nn not null,
    service_type varchar2(11) constraint service_record_type_nn not null,
    cost number(8,2) constraint service_record_cost_nn not null,
    description varchar2(100),
    constraint service_record_pk primary key (service_no, vin),
    constraint service_record_vin_fk foreign key (vin) references vehicle(vin),
    constraint service_record_cost_ck check (cost >= 0),
    constraint service_record_type_ck check (service_type in ('MAINTENANCE', 'REPAIR', 'INSPECTION', 'DETAILING', 'WARRANTY'))
);

create table works_on (
    vin char(17),
    service_no number(3),
    emp_id number(5),
    hours number(3,1) constraint works_on_hours_nn not null,
    constraint works_on_pk primary key (vin, service_no, emp_id),
    constraint works_on_service_fk foreign key (service_no, vin) references service_record(service_no, vin) on delete cascade,
    constraint works_on_emp_id_fk foreign key (emp_id) references employee(emp_id),
    constraint works_on_hours_ck check (hours > 0 and hours <= 24)
);

create table customer (
    customer_id number(6) constraint customer_customer_id_pk primary key,
    first_name varchar2(20) constraint customer_first_name_nn not null,
    last_name varchar2(20) constraint customer_last_name_nn not null,
    email varchar2(50) constraint customer_email_nn not null,
    birth_date date constraint customer_birth_date_nn not null,
    constraint customer_email_uk unique (email),
    constraint customer_email_ck check (email like '%@%')
);

create table customer_phone_no (
    customer_id number(6),
    phone_no varchar2(16) constraint customer_phone_no_nn not null,
    constraint customer_phone_no_pk primary key (customer_id, phone_no),
    constraint customer_phone_no_cust_id_fk foreign key (customer_id) references customer(customer_id),
    constraint customer_phone_no_ck check (regexp_like(phone_no, '^\+?[0-9]{7,15}$'))
);

create table test_drives (
    customer_id number(6),
    vin char(17),
    drive_date date default sysdate constraint test_drives_drive_date_nn not null,
    constraint test_drives_pk primary key (customer_id, vin),
    constraint test_drives_customer_id_fk foreign key (customer_id) references customer(customer_id),
    constraint test_drives_vin_fk foreign key (vin) references vehicle(vin)
);

create table sale (
    customer_id number(6) constraint sale_customer_id_nn not null,
    emp_id number(5) constraint sale_emp_id_nn not null,
    vin char(17) constraint sale_vin_nn not null,
    sale_date date default sysdate,
    sale_price number(10,2) constraint sale_sale_price_nn not null,
    payment_method varchar2(13) constraint sale_payment_method_nn not null,
    constraint sale_pk primary key (customer_id, emp_id, vin),
    constraint sale_customer_id_fk foreign key (customer_id) references customer(customer_id),
    constraint sale_emp_id_fk foreign key (emp_id) references employee(emp_id),
    constraint sale_vin_fk foreign key (vin) references vehicle(vin),
    constraint sale_sale_price_ck check (sale_price > 0),
    constraint sale_payment_method_ck check (payment_method in ('CASH', 'CARD', 'BANK_TRANSFER', 'FINANCE'))
);

-- Triggers

create or replace trigger branch_opening_date_trg_iu
before insert or update of opening_date on branch
for each row
begin
    if :new.opening_date > sysdate then
        raise_application_error(-20001, 'Opening date cannot be in the future.');
    end if;
end;
/

create or replace trigger employee_hire_date_trg_iu
before insert or update of hire_date on employee
for each row
begin
    if :new.hire_date > sysdate then
        raise_application_error(-20002, 'Hire date cannot be in the future.');
    end if;
end;
/

create or replace trigger sale_sale_date_trg_iu
before insert or update of sale_date on sale
for each row
begin
    if :new.sale_date > sysdate then
        raise_application_error(-20003, 'Sale date cannot be in the future.');
    end if;
end;
/

create or replace trigger test_drives_drive_date_trg_iu
before insert or update of drive_date on test_drives
for each row
begin
    if :new.drive_date > sysdate then
        raise_application_error(-20004, 'Drive date cannot be in the future.');
    end if;
end;
/

create or replace trigger customer_birth_date_trg_iu
before insert or update of birth_date on customer
for each row
begin
    if :new.birth_date > sysdate then
        raise_application_error(-20005, 'Birth date cannot be in the future.');
    elsif months_between(sysdate, :new.birth_date) < 216 then
        raise_application_error(-20006, 'Customer must be at least 18 years old.');
    end if;
end;
/

create or replace trigger vehicle_year_trg_iu
before insert or update of year on vehicle
for each row
declare
    earlier_services number;
begin
    if :new.year > extract(year from sysdate) then
        raise_application_error(-20007, 'Year of manufacture cannot be greater than the current year.');
    end if;
    select count(*) into earlier_services from service_record
    where vin = :new.vin and extract(year from service_date) < :new.year;
    if earlier_services > 0 then
        raise_application_error(-20008, 'Year of manufacture cannot be later than a service date of this vehicle.');
    end if;
end;
/

create or replace trigger service_record_date_trg_iu
before insert or update of service_date, vin on service_record
for each row
declare
    vehicle_year number;
begin
    if :new.service_date > sysdate then
        raise_application_error(-20009, 'Service date cannot be in the future.');
    end if;
    select max(year) into vehicle_year from vehicle where vin = :new.vin;
    if extract(year from :new.service_date) < vehicle_year then
        raise_application_error(-20010, 'Service date cannot be earlier than the year of manufacture of the vehicle.');
    end if;
end;
/

create or replace trigger branch_mgr_id_trg_iu
before insert or update of mgr_id on branch
for each row
when (new.mgr_id is not null)
declare
    works_here number;
begin
    select count(*) into works_here from employee
    where emp_id = :new.mgr_id and branch_id = :new.branch_id;
    if works_here = 0 then
        raise_application_error(-20011, 'The manager of a branch must be an employee of that branch.');
    end if;
end;
/

create or replace trigger employee_branch_id_trg_u
before update of branch_id on employee
for each row
when (new.branch_id <> old.branch_id)
declare
    managed number;
begin
    select count(*) into managed from branch
    where mgr_id = :old.emp_id and branch_id <> :new.branch_id;
    if managed > 0 then
        raise_application_error(-20012, 'This employee manages a branch and cannot be moved to another branch.');
    end if;
end;
/

create or replace trigger employee_super_id_trg_iu
after insert or update of super_id on employee
declare
    total number;
    reachable number;
begin
    select count(*) into total from employee;
    select count(*) into reachable from employee
    start with super_id is null
    connect by prior emp_id = super_id;
    if reachable < total then
        raise_application_error(-20013, 'Supervision cycle: an employee cannot directly or indirectly supervise their own supervisor.');
    end if;
end;
/

create or replace trigger works_on_last_emp_trg_du
after delete or update of vin, service_no on works_on
declare
    no_employee number;
    mutating_table exception;
    pragma exception_init(mutating_table, -4091);
begin
    select count(*) into no_employee from service_record s
    where not exists (select * from works_on w where w.vin = s.vin and w.service_no = s.service_no);
    if no_employee > 0 then
        raise_application_error(-20014, 'A service record must be worked on by at least one employee.');
    end if;
exception
    -- raised only when the service record itself is deleted (on delete cascade), which is allowed
    when mutating_table then
        null;
end;
/

create or replace trigger sale_branch_trg_iu
before insert or update of emp_id, vin on sale
for each row
declare
    same_branch number;
begin
    select count(*) into same_branch from employee e, vehicle v
    where e.branch_id = v.branch_id and e.emp_id = :new.emp_id and v.vin = :new.vin;
    if same_branch = 0 then
        raise_application_error(-20015, 'The employee must work at the branch that stocks the vehicle.');
    end if;
end;
/

create or replace trigger sale_vin_trg_iu
after insert or update of vin on sale
declare
    sold_twice number;
begin
    select count(*) into sold_twice from (select vin from sale group by vin having count(*) > 1);
    if sold_twice > 0 then
        raise_application_error(-20016, 'This vehicle has already been sold.');
    end if;
end;
/

create or replace trigger test_drives_vin_trg_iu
before insert or update of vin on test_drives
for each row
declare
    sold number;
begin
    select count(*) into sold from sale where vin = :new.vin;
    if sold > 0 then
        raise_application_error(-20017, 'This vehicle has already been sold and cannot be test driven.');
    end if;
end;
/
