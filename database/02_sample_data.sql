-- CMP 320 Project Stage 2 - MotorVault: sample data (run after 01_create_tables.sql)

insert into branch values (1, 'MotorVault Dubai', to_date('15-03-2015', 'DD-MM-YYYY'), 'Sheikh Zayed Road', 'Dubai', 'DUBAI', null);
insert into branch values (2, 'MotorVault Abu Dhabi', to_date('01-09-2016', 'DD-MM-YYYY'), 'Airport Road', 'Abu Dhabi', 'ABU DHABI', null);
insert into branch values (3, 'MotorVault Sharjah', to_date('20-01-2018', 'DD-MM-YYYY'), 'Al Wahda Street', 'Sharjah', 'SHARJAH', null);
insert into branch values (4, 'MotorVault Ajman', to_date('10-06-2020', 'DD-MM-YYYY'), 'Sheikh Khalifa Street', 'Ajman', 'AJMAN', null);
insert into branch values (5, 'MotorVault Ras Al Khaimah', to_date('05-11-2022', 'DD-MM-YYYY'), 'Al Muntasir Road', 'Ras Al Khaimah', 'RAS AL KHAIMAH', null);

insert into employee values (101, 'Mohamed', 'Al Mansoori', 'MANAGER', 32000, to_date('15-03-2015', 'DD-MM-YYYY'), 1, null);
insert into employee values (102, 'Abdulla', 'Al Hammadi', 'SALES', 14500, to_date('01-02-2016', 'DD-MM-YYYY'), 1, 101);
insert into employee values (103, 'Ali', 'Al Nuaimi', 'TECHNICIAN', 9800, to_date('20-06-2015', 'DD-MM-YYYY'), 1, 101);
insert into employee values (104, 'Fatima', 'Al Zaabi', 'MANAGER', 30000, to_date('01-09-2016', 'DD-MM-YYYY'), 2, 101);
insert into employee values (105, 'Omar', 'Al Shamsi', 'SALES', 13800, to_date('10-04-2017', 'DD-MM-YYYY'), 2, 104);
insert into employee values (106, 'Hassan', 'Al Ketbi', 'TECHNICIAN', 9500, to_date('05-11-2018', 'DD-MM-YYYY'), 2, 104);
insert into employee values (107, 'Ahmed', 'Al Qasimi', 'MANAGER', 28000, to_date('20-01-2018', 'DD-MM-YYYY'), 3, 101);
insert into employee values (108, 'Maha', 'Al Suwaidi', 'SALES', 12500, to_date('18-08-2019', 'DD-MM-YYYY'), 3, 107);
insert into employee values (109, 'Khalid', 'Al Marri', 'MANAGER', 26500, to_date('10-06-2020', 'DD-MM-YYYY'), 4, 101);
insert into employee values (110, 'Mariam', 'Al Falasi', 'MANAGER', 26000, to_date('05-11-2022', 'DD-MM-YYYY'), 5, 101);

update branch set mgr_id = 101 where branch_id = 1;
update branch set mgr_id = 104 where branch_id = 2;
update branch set mgr_id = 107 where branch_id = 3;
update branch set mgr_id = 109 where branch_id = 4;
update branch set mgr_id = 110 where branch_id = 5;

insert into branch_phone_no values (1, '+97143216540');
insert into branch_phone_no values (1, '+97143216541');
insert into branch_phone_no values (2, '+97126784512');
insert into branch_phone_no values (3, '+97165553021');
insert into branch_phone_no values (4, '+97167442190');
insert into branch_phone_no values (5, '+97172284466');

insert into manufacturer values (1, 'Toyota', 'Japan');
insert into manufacturer values (2, 'Nissan', 'Japan');
insert into manufacturer values (3, 'BMW', 'Germany');
insert into manufacturer values (4, 'Mercedes-Benz', 'Germany');
insert into manufacturer values (5, 'Ford', 'United States');
insert into manufacturer values (6, 'Hyundai', 'South Korea');

insert into vehicle values ('JTMHY7AJ5R4012345', 0, 'Land Cruiser', 2024, 'NEW', 'White', 285000, 1, 1);
insert into vehicle values ('JN8AY2NF6P9203871', 0, 'Patrol', 2023, 'NEW', 'Black', 255000, 1, 2);
insert into vehicle values ('5UXCR6C09M9E41726', 48000, 'X5', 2021, 'USED', 'Blue', 189000, 1, 3);
insert into vehicle values ('WDDWF4KB7NR615208', 22000, 'C200', 2022, 'CERTIFIED', 'Silver', 165000, 2, 4);
insert into vehicle values ('4T1G11AK3RU258934', 0, 'Camry', 2024, 'NEW', 'Grey', 105000, 2, 1);
insert into vehicle values ('1FA6P8CF4L5137642', 61000, 'Mustang', 2020, 'USED', 'Red', 135000, 2, 5);
insert into vehicle values ('KM8JB3AE2PU194573', 0, 'Tucson', 2023, 'NEW', 'White', 98000, 3, 6);
insert into vehicle values ('1N4BL4BV8KC176390', 87000, 'Altima', 2019, 'USED', 'Silver', 52000, 3, 2);
insert into vehicle values ('JTDEPMAE1NJ208416', 30500, 'Corolla', 2022, 'CERTIFIED', 'White', 68000, 4, 1);
insert into vehicle values ('5NPEL4JA9MH085127', 54000, 'Sonata', 2021, 'USED', 'Black', 59000, 5, 6);

insert into vehicle_feature values ('JTMHY7AJ5R4012345', 'Sunroof');
insert into vehicle_feature values ('JTMHY7AJ5R4012345', '360 Camera');
insert into vehicle_feature values ('JN8AY2NF6P9203871', 'Leather Seats');
insert into vehicle_feature values ('5UXCR6C09M9E41726', 'Panoramic Roof');
insert into vehicle_feature values ('WDDWF4KB7NR615208', 'Apple CarPlay');
insert into vehicle_feature values ('4T1G11AK3RU258934', 'Lane Departure Warning');
insert into vehicle_feature values ('1FA6P8CF4L5137642', 'Premium Sound System');
insert into vehicle_feature values ('KM8JB3AE2PU194573', 'Blind Spot Monitor');

insert into customer values (1001, 'Saeed', 'Al Mazrouei', 'saeed.mazrouei@gmail.com', to_date('12-04-1985', 'DD-MM-YYYY'));
insert into customer values (1002, 'Aisha', 'Al Dhaheri', 'aisha.dhaheri@outlook.com', to_date('30-09-1992', 'DD-MM-YYYY'));
insert into customer values (1003, 'Rashid', 'Al Kaabi', 'rashid.kaabi@gmail.com', to_date('03-12-1978', 'DD-MM-YYYY'));
insert into customer values (1004, 'Noura', 'Al Mheiri', 'noura.mheiri@yahoo.com', to_date('21-06-1996', 'DD-MM-YYYY'));
insert into customer values (1005, 'Yousef', 'Al Blooshi', 'yousef.blooshi@gmail.com', to_date('17-02-1988', 'DD-MM-YYYY'));
insert into customer values (1006, 'Sara', 'Al Hosani', 'sara.hosani@hotmail.com', to_date('08-11-1990', 'DD-MM-YYYY'));
insert into customer values (1007, 'Hamad', 'Al Ameri', 'hamad.ameri@gmail.com', to_date('25-07-1983', 'DD-MM-YYYY'));
insert into customer values (1008, 'Huda', 'Al Tamimi', 'huda.tamimi@icloud.com', to_date('14-01-2001', 'DD-MM-YYYY'));

insert into customer_phone_no values (1001, '+971501234567');
insert into customer_phone_no values (1001, '+971551234567');
insert into customer_phone_no values (1002, '+971502345678');
insert into customer_phone_no values (1003, '+971563456789');
insert into customer_phone_no values (1004, '+971524567890');
insert into customer_phone_no values (1005, '+971585678901');
insert into customer_phone_no values (1006, '+971506789012');
insert into customer_phone_no values (1007, '+971557890123');
insert into customer_phone_no values (1008, '+971528901234');

insert into service_record values (1, '5UXCR6C09M9E41726', to_date('14-05-2023', 'DD-MM-YYYY'), 'MAINTENANCE', 850, 'Oil and filter change');
insert into service_record values (2, '5UXCR6C09M9E41726', to_date('03-02-2025', 'DD-MM-YYYY'), 'REPAIR', 2400, 'Front brake pads replaced');
insert into service_record values (1, 'WDDWF4KB7NR615208', to_date('21-08-2024', 'DD-MM-YYYY'), 'INSPECTION', 300, 'Certified pre-owned inspection');
insert into service_record values (1, '1FA6P8CF4L5137642', to_date('09-11-2025', 'DD-MM-YYYY'), 'REPAIR', 3150, 'Clutch replacement');
insert into service_record values (1, '1N4BL4BV8KC176390', to_date('18-01-2026', 'DD-MM-YYYY'), 'MAINTENANCE', 600, 'Major service at 80000 km');
insert into service_record values (1, 'JTDEPMAE1NJ208416', to_date('02-03-2026', 'DD-MM-YYYY'), 'DETAILING', 450, null);

insert into works_on values ('5UXCR6C09M9E41726', 1, 103, 2.5);
insert into works_on values ('5UXCR6C09M9E41726', 2, 103, 4);
insert into works_on values ('5UXCR6C09M9E41726', 2, 106, 1.5);
insert into works_on values ('WDDWF4KB7NR615208', 1, 106, 2);
insert into works_on values ('1FA6P8CF4L5137642', 1, 106, 6);
insert into works_on values ('1N4BL4BV8KC176390', 1, 103, 3);
insert into works_on values ('JTDEPMAE1NJ208416', 1, 106, 2);

insert into test_drives values (1001, 'JN8AY2NF6P9203871', to_date('08-01-2026', 'DD-MM-YYYY'));
insert into test_drives values (1003, '5UXCR6C09M9E41726', to_date('14-02-2026', 'DD-MM-YYYY'));
insert into test_drives values (1002, 'WDDWF4KB7NR615208', to_date('20-03-2026', 'DD-MM-YYYY'));
insert into test_drives values (1008, 'KM8JB3AE2PU194573', to_date('25-04-2026', 'DD-MM-YYYY'));
insert into test_drives values (1005, 'KM8JB3AE2PU194573', to_date('02-05-2026', 'DD-MM-YYYY'));
insert into test_drives values (1006, 'JTDEPMAE1NJ208416', to_date('11-06-2026', 'DD-MM-YYYY'));
insert into test_drives values (1007, '5NPEL4JA9MH085127', to_date('30-07-2026', 'DD-MM-YYYY'));
insert into test_drives values (1004, '4T1G11AK3RU258934', to_date('27-09-2026', 'DD-MM-YYYY'));

insert into sale values (1001, 102, 'JN8AY2NF6P9203871', to_date('15-01-2026', 'DD-MM-YYYY'), 249000, 'BANK_TRANSFER');
insert into sale values (1003, 102, '5UXCR6C09M9E41726', to_date('20-02-2026', 'DD-MM-YYYY'), 182500, 'FINANCE');
insert into sale values (1002, 105, 'WDDWF4KB7NR615208', to_date('28-03-2026', 'DD-MM-YYYY'), 160000, 'CARD');
insert into sale values (1005, 108, 'KM8JB3AE2PU194573', to_date('09-05-2026', 'DD-MM-YYYY'), 96500, 'CASH');
insert into sale values (1006, 109, 'JTDEPMAE1NJ208416', to_date('18-06-2026', 'DD-MM-YYYY'), 66000, 'FINANCE');
insert into sale values (1007, 110, '5NPEL4JA9MH085127', to_date('03-08-2026', 'DD-MM-YYYY'), 57500, 'CARD');

commit;
