# Aesthetics Salon Management System

## Project Overview

Aesthetics Salon Management System is a console-based Java application developed using Object-Oriented Programming (OOP) concepts.

The purpose of this project is to manage salon customers, staff members, salon services, and appointments in an organized way.

The system allows the user to:

* Add customers
* View customers
* View salon staff
* View salon services
* Book appointments
* View appointments

---

# Student Information(Individual)

Name: Hira Tabasum
CMS ID: 023-25-0047
Section: BSCS(D)

---

# OOP Concepts Used

## Classes and Objects

The project is developed using multiple classes and objects such as:

* Customer
* Staff
* SalonService
* Appointment
* Person
* main

---

## Inheritance

Inheritance is implemented by extending Customer and Staff classes from the Person class.

Examples:

* Customer extends Person
* Staff extends Person

---

## Abstraction

The Person class is created as an abstract class to represent common information shared by customers and staff.

The abstract method:
displayInfo()

is implemented in child classes.

---

## Encapsulation

Data members are protected or private and accessed using getter methods.

Examples:

* getCustomerId()
* getServiceName()
* getPhone()

---

## Exception Handling

The project uses try-catch blocks to handle invalid user input and prevent the system from crashing.

---

## ArrayLists

The system uses ArrayLists to dynamically store:

* Customers
* Staff Members
* Services
* Appointments

---

# Classes Description

## Person.java

Abstract parent class containing common attributes such as name and phone number.

---

## Customer.java

Child class of Person used to store customer information and display customer details.

---

## Staff.java

Child class of Person used to store staff information including specialization.

---

## SalonService.java

Stores service details including service ID, service name, and price.

---

## Appointment.java

Stores appointment details such as customer, staff member, selected service, appointment date, and status.

---

## Main.java

Contains the menu-driven system and controls all program operations.

---

# Features

* Add Customer
* View Customers
* View Staff
* View Services
* Add Appointment
* View Appointments

---

# How to Run the Project

## Compile the Program

javac *.java

---

## Run the Program

java Main

---

# Project Outcome

This project helped in understanding practical implementation of Object-Oriented Programming concepts in Java including inheritance, abstraction, encapsulation, exception handling, and dynamic data storage using ArrayLists.

---

# Demo Video Link

https://drive.google.com/drive/folders/1VhSZmbiW8IvR5zeOPBU7dM42U12qx5vJ?usp=drive_link

---

# GitHub Repository Link

https://github.com/HiraTabasum-hub/Aesthetics-Salon-Management-System
