# Employee Payroll App

## Overview
A Spring Boot REST API application for Employee Payroll Service.

## Tech Stack
- Java
- Spring Boot
- Maven
- H2 Database

---

## UC1: Create Employee Payroll App
- Created Spring Boot project using Spring Initializer
- Added required dependencies

---

## UC2: Create REST Controller
- Implemented EmployeePayrollController
- Added endpoints for GET, POST, PUT, DELETE
- Tested APIs using curl commands

---

## Endpoints

### GET
/employeepayrollservice/

### GET by ID
/employeepayrollservice/get/{id}

### POST
/employeepayrollservice/create

### PUT
/employeepayrollservice/update

### DELETE
/employeepayrollservice/delete/{id}

---

## Run Application
mvn spring-boot:run

---

## Test using curl (Windows PowerShell)

### Create (use data.json)
curl.exe -X POST -H "Content-Type: application/json" --data-binary "@data.json" http://localhost:8080/employeepayrollservice/create

### Get
curl.exe http://localhost:8080/employeepayrollservice/get/1

### Update (update data.json)
curl.exe -X PUT -H "Content-Type: application/json" --data-binary "@data.json" http://localhost:8080/employeepayrollservice/update

### Delete
curl.exe -X DELETE http://localhost:8080/employeepayrollservice/delete/1