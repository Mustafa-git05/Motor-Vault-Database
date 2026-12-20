-- CMP 320 Project Stage 2 - MotorVault: DML for every table and SELECT queries
-- Run after 01_create_tables.sql and 02_sample_data.sql.
-- Part A adds a new branch, manager, vehicle and customer, changes them, then deletes them again,
-- so the sample data is left the same once the whole part has run.

-- =====================================================================
-- Part A: INSERT, UPDATE and DELETE for each table
-- =====================================================================

-- MANUFACTURER
insert into manufacturer values (7, 'Kia', 'Korea');
update manufacturer set country = 'South Korea' where manufacturer_id = 7;

-- BRANCH (manager is set once the employee exists)
insert into branch values (6, 'MotorVault Fujairah', to_date('01-02-2024', 'DD-MM-YYYY'), 'Hamad Bin Abdullah Road', 'Fujairah', 'FUJAIRAH', null);
update branch set street = 'Corniche Road' where branch_id = 6;

-- EMPLOYEE
insert into employee values (111, 'Salem', 'Al Naqbi', 'MANAGER', 25000, to_date('01-02-2024', 'DD-MM-YYYY'), 6, 101);
update employee set salary = 25500 where emp_id = 111;
update branch set mgr_id = 111 where branch_id = 6;

-- BRANCH_PHONE_NO
insert into branch_phone_no values (6, '+97192221100');
update branch_phone_no set branch_phone_no = '+97192221101' where branch_id = 6 and branch_phone_no = '+97192221100';

-- VEHICLE
insert into vehicle values ('KNDJ23AU5R7123456', 0, 'Sportage', 2024, 'NEW', 'Blue', 99000, 6, 7);
update vehicle set price = 97500 where vin = 'KNDJ23AU5R7123456';

-- VEHICLE_FEATURE
insert into vehicle_feature values ('KNDJ23AU5R7123456', 'Heated Seats');
update vehicle_feature set feature = 'Ventilated Seats' where vin = 'KNDJ23AU5R7123456' and feature = 'Heated Seats';

-- CUSTOMER
insert into customer values (1009, 'Khalifa', 'Al Romaithi', 'khalifa.romaithi@gmail.com', to_date('19-03-1994', 'DD-MM-YYYY'));
update customer set email = 'k.romaithi@outlook.com' where customer_id = 1009;

-- CUSTOMER_PHONE_NO
insert into customer_phone_no values (1009, '+971509990011');
update customer_phone_no set phone_no = '+971559990011' where customer_id = 1009 and phone_no = '+971509990011';

-- SERVICE_RECORD
insert into service_record values (1, 'KNDJ23AU5R7123456', to_date('01-10-2026', 'DD-MM-YYYY'), 'INSPECTION', 250, 'Pre-delivery inspection');
update service_record set cost = 300 where service_no = 1 and vin = 'KNDJ23AU5R7123456';

-- WORKS_ON (two employees, so one of them can be removed)
insert into works_on values ('KNDJ23AU5R7123456', 1, 111, 1.5);
insert into works_on values ('KNDJ23AU5R7123456', 1, 103, 2);
update works_on set hours = 2.5 where vin = 'KNDJ23AU5R7123456' and service_no = 1 and emp_id = 103;

-- TEST_DRIVES
insert into test_drives values (1009, 'KNDJ23AU5R7123456', to_date('20-10-2026', 'DD-MM-YYYY'));
update test_drives set drive_date = to_date('22-10-2026', 'DD-MM-YYYY') where customer_id = 1009 and vin = 'KNDJ23AU5R7123456';

-- SALE
insert into sale values (1009, 111, 'KNDJ23AU5R7123456', to_date('01-11-2026', 'DD-MM-YYYY'), 96000, 'CARD');
update sale set payment_method = 'FINANCE' where customer_id = 1009 and emp_id = 111 and vin = 'KNDJ23AU5R7123456';

-- DELETE: children first, then parents
delete from sale where customer_id = 1009 and emp_id = 111 and vin = 'KNDJ23AU5R7123456';
delete from test_drives where customer_id = 1009 and vin = 'KNDJ23AU5R7123456';
delete from works_on where vin = 'KNDJ23AU5R7123456' and service_no = 1 and emp_id = 103;
-- deleting the service record also removes its last WORKS_ON row (on delete cascade)
delete from service_record where service_no = 1 and vin = 'KNDJ23AU5R7123456';
delete from customer_phone_no where customer_id = 1009;
delete from vehicle_feature where vin = 'KNDJ23AU5R7123456';
delete from vehicle where vin = 'KNDJ23AU5R7123456';
delete from customer where customer_id = 1009;
delete from branch_phone_no where branch_id = 6;
update branch set mgr_id = null where branch_id = 6;
delete from employee where emp_id = 111;
delete from branch where branch_id = 6;
delete from manufacturer where manufacturer_id = 7;

commit;

-- =====================================================================
-- Part B: SELECT queries
-- =====================================================================

-- Q1. Equi join: vehicles with their manufacturer and branch
select v.vin, v.model, v.year, m.name manufacturer, b.branch_name
from vehicle v, manufacturer m, branch b
where v.manufacturer_id = m.manufacturer_id and v.branch_id = b.branch_id
order by v.vin;

-- Q2. Natural join: sales with the customer's name
select customer_id, first_name, last_name, vin, to_char(sale_date, 'DD-MM-YYYY') sale_date, sale_price
from sale natural join customer
order by customer_id;

-- Q3. Outer join: every vehicle and its sale, if it has one
select v.vin, v.model, to_char(s.sale_date, 'DD-MM-YYYY') sale_date, s.sale_price
from vehicle v left outer join sale s on v.vin = s.vin
order by v.vin;

-- Q4. Self join: employees and their supervisors
select e.emp_id, e.first_name || ' ' || e.last_name employee,
       s.emp_id supervisor_id, s.first_name || ' ' || s.last_name supervisor
from employee e, employee s
where e.super_id = s.emp_id
order by e.emp_id;

-- Q5. Aggregate with subquery: employees paid above the company average, per branch
select branch_id, count(*) above_average, max(salary) highest_salary
from employee
where salary > (select avg(salary) from employee)
group by branch_id
order by branch_id;

-- Q6. Aggregate with subquery: branches that stock more vehicles than the average branch
select branch_id, count(*) vehicles
from vehicle
group by branch_id
having count(*) > (select avg(count(*)) from vehicle group by branch_id)
order by branch_id;

-- Q7. Multi-row subquery: customers who bought a vehicle
select customer_id, first_name, last_name, email
from customer
where customer_id in (select customer_id from sale)
order by customer_id;

-- Q8. Multi-row subquery: vehicles that were never test driven
select vin, model, year, price
from vehicle
where vin not in (select vin from test_drives)
order by vin;

-- Q9. Three levels of nested subqueries: customers who bought a Japanese vehicle
select customer_id, first_name, last_name
from customer
where customer_id in (select customer_id from sale
                      where vin in (select vin from vehicle
                                    where manufacturer_id in (select manufacturer_id from manufacturer
                                                              where country = 'Japan')))
order by customer_id;
