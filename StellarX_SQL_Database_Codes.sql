CREATE DATABASE StellarX;

USE StellarX;

CREATE TABLE Employees
(
empid INT PRIMARY KEY auto_increment,
name VARCHAR(100),
username VARCHAR(100) NOT NULL,
password VARCHAR(50) NOT NULL,
authkey INT NOT NULL,
department VARCHAR(100) NOT NULL
);


SELECT * FROM Employees;
