/*
CREATE TABLE employee (
    emp_Id      VARCHAR(9) PRIMARY KEY,
    firstname   VARCHAR(10) NOT NULL,
    lastname    VARCHAR(10) NOT NULL,
    job         VARCHAR(10) NOT NULL,
    mobile      VARCHAR(10),
    email       VARCHAR(30) UNIQUE NOT NULL,
    manager_Id  VARCHAR(10),
    CONSTRAINT fk_manager FOREIGN KEY (manager_Id) REFERENCES employee(emp_Id)
);

{
  "empId": "SUTH25012",
  "firstName": "Krishna",
  "lastName": "Yadav",
  "job": "Training/Bench",
  "mobile": "9999272727",
  "email": "krishna.yadav@suth.com",
  "manager": {"empId":"SUTH21011"}
}
{
  "empId": "SUTH22012",
  "firstName": "Anitha",
  "lastName": "Banoth",
  "job": "Software Engineer",
  "mobile": "9230238275",
  "email": "anitha.banoth@suth.com",
  "manager": {"empId":"SUTH21011"}
}
{
  "empId": "SUTH21011",
  "firstName": "Kedha",
  "lastName": "Palthya",
  "job": "Ad-Ops Manager",
  "mobile": "8888979945",
  "email": "kedha.palthya@suth.com",
  "manager": null
}
{
  "empId": "SUTH23001",
  "firstName": "NADEEM",
  "lastName": "SHAIK",
  "job": "CLOUD_TESTER",
  "mobile": "9090972445",
  "email": "nad.shaik@suth.com",
  "manager": {"empId":"SUTH20001"}
}

















insert into employee(emp_id,first_name,last_name,job,mobile,email,manager_id)
values('SUTH23001','NADEEM','SHAIK','CLOUD_TESTER','9090972445','nad.shaik@suth.com','SUTH20001');

insert into employee(emp_id,first_name,last_name,job,mobile,email,manager_id)
values('SUTH24002','ANUSHA','KRISHNA','Software Engineer','9090272445','anusha.krishna@suth.com','SUTH20001');

insert into employee(emp_id,first_name,last_name,job,mobile,email,manager_id)
values('SUTH21011','Kedha','Palthya','Ad-Ops Manager','8888979945','kedha.palthya@suth.com',NULL);

insert into employee(emp_id,first_name,last_name,job,mobile,email,manager_id)
values('SUTH22012','Anitha','Banoth','Software Engineer','9230238275','anitha.banoth@suth.com','SUTH21011');

insert into employee(emp_id,first_name,last_name,job,mobile,email,manager_id)
values('SUTH25012','Krishna','Yadav','Training/Bench','9999272727','krishna.yadav@suth.com','SUTH21011');


create table public_holidays(id number generated always as identity primary key ,date DATE NOT NULL, holiday_details VARCHAR2(100) NOT NULL)

insert into public_holidays(date,holiday_details) values (Date '2025-10-02','Gandhi Jayanti');
insert into public_holidays(date,holiday_details) values (Date '2025-10-31','Diwali(observed)');
insert into public_holidays(date,holiday_details) values (Date '2025-10-25','Christmas Day');
insert into public_holidays(date,holiday_details) values (Date '2026-01-01','New Years day');

/*
Create table leave_request(id              NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    emp_id          VARCHAR2(10) NOT NULL,
    manager_id      VARCHAR2(10) NOT NULL,
    from_date       DATE NOT NULL,
    to_date         DATE NOT NULL,
    leave_type      VARCHAR2(20) NOT NULL,
    number_of_days  NUMBER NOT NULL,
    date_applied    DATE NOT NULL,
    leave_status    VARCHAR2(20) NOT NULL,
    remarks         VARCHAR2(200),
    CONSTRAINT fk_leave_emp FOREIGN KEY (emp_id) REFERENCES employees(emp_id),
    CONSTRAINT fk_leave_mgr FOREIGN KEY (manager_id) REFERENCES employees(emp_id))
    
   

INSERT INTO leave_requests (emp_id, manager_id, from_date, to_date, leave_type,
                            number_of_days, date_applied, leave_status, remarks)
VALUES ('SUTH24001','SUTH23001', DATE '2025-10-05', DATE '2025-10-07',
        'CASUAL', 3, SYSDATE, 'APPLIED', NULL);
                            
                            
INSERT INTO leave_request (emp_id, manager_id, from_date, to_date, leave_type,
                            number_of_days, date_applied, leave_status, remarks)

INSERT INTO leave_request (emp_id, manager_id, from_date, to_date, leave_type,
                            number_of_days, date_applied, leave_status, remarks)

INSERT INTO leave_request (emp_id, manager_id, from_date, to_date, leave_type,
                            number_of_days, date_applied, leave_status, remarks)
*/