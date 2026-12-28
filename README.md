# DCIT 201 - Programming I Assignment 1

**Name:** Dennis Adorku
**Student ID:** 22438936  
**GitHub Repository:** https://github.com/T-nine95/dcit201-assignment1-java-22438936

## Introduction

This repository contains my solutions to Assignment 1 for DCIT 201 - Programming I.

The assignment demonstrates four important Object-Oriented Programming concepts in Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction


## How to Run the Programs

Each question is stored in a separate folder.

### Question 1 - Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest

Question 2 - Inheritance 

cd q2-inheritance
javac *.java
java VehicleTest

Question 3 - Polymorphism

cd q3-polymorphism
javac *.java
java PayrollTest

Question 4 - Abstraction

cd q4-abstraction
javac *.java
java NotificationTest



Question 1 - Encapsulation

Why there is no setBalance() or getPin()

The class does not have a setBalance() method because the balance should not be changed directly from outside the class. All changes to the balance must go through methods such as deposit(), withdraw() and transfer(), which check the rules before making changes.

The class does not have a getPin() method because the PIN is private and should remain secret. Allowing other classes to access the PIN could expose the wallet owner’s security information.

What could go wrong if balance were public?

If the balance were public, other parts of the program could change it directly without following the wallet’s rules. For example, someone could increase the balance without making a valid deposit or change it to a negative amount. Keeping the balance private protects the wallet’s data and ensures that transactions follow the required rules.

Question 2 - Inheritance

Class Hierarchy

The inheritance structure is:
             Vehicle
          /     |      \
      Trotro   Taxi         
                       IntercityBus
                         |
                       VipBus

   The Vehicle class is the parent class. Trotro, Taxi and IntercityBus inherit from Vehicle. VipBus inherits from IntercityBus.


   Final Method

The getRegistrationNumber() method in Vehicle is declared final. This means that subclasses such as Taxi cannot override it.

When I attempted to override getRegistrationNumber() in Taxi, Java produced a compilation error because a final method cannot be overridden.


Question 3 - Polymorphism

Compile-Time and Run-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class. The calculateBonus() method has two versions: one accepts an Employee object, while the other accepts an Employee object and a percentage.

Run-time polymorphism is demonstrated through method overriding. The subclasses HourlyEmployee, CommissionEmployee and Intern provide their own implementations of methods inherited from Employee.

Why Each Employee Prints the Correct Role

Although the array is declared as Employee[], it can store objects of subclasses such as HourlyEmployee, CommissionEmployee and Intern.

Java uses the actual object type at run time when calling overridden methods. Therefore, each employee displays the correct role and calculates pay according to its own class.

Question 4 - Abstraction

Attempting to Create a Notification Object

When I attempted to create an object using new Notification(…) in the main method, Java produced a compilation error because Notification is an abstract class.

Why Notification Is an Abstract Class and Schedulable Is an Interface

Notification is an abstract class because it provides common fields and methods that all notification types can share. It also declares abstract methods that must be implemented by its subclasses.

Schedulable is an interface because it defines a method that classes capable of scheduling notifications must implement. It provides a common contract for scheduling without requiring those classes to share the same parent-class implementation.

Use of AI Tools

I used ChatGPT as an AI tool to assist with understanding the assignment requirements, Java concepts and error messages. I also used it for guidance during the implementation process. I reviewed the work and used the explanations to improve my understanding of the programming concepts.