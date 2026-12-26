# DCIT 201 – Programming I Assignment 1

## Student Information

- **Full Name:** Ofei Alexander Kwasi
- **Student ID:** 22483354
- **Course:** DCIT 201 – Programming I
- **Assignment:** Assignment 1 – Object-Oriented Programming in Java

## GitHub Repository

[https://github.com/Calculus01-code/dcit201-assignment1-java-22483354](https://github.com/Calculus01-code/dcit201-assignment1-java-22483354)

## Project Description

This assignment demonstrates the four major principles of Object-Oriented Programming (OOP) using Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is stored in its own folder. The programs are designed to compile and run independently.

## Project Structure

```text
DCIT201-Assignment1-Java/
│
├── .gitignore
├── README.md
│
├── q1-encapsulation/
│   └── Java source files
│
├── q2-inheritance/
│   └── Java source files
│
├── q3-polymorphism/
│   └── Java source files
│
└── q4-abstraction/
    └── Java source files
```

---

# Question 1: Encapsulation – Mobile Money Wallet

## Description

This question demonstrates encapsulation by implementing a Mobile Money Wallet system.

The wallet protects its internal data using private fields and provides public methods to perform transactions safely.

The system supports:

- Depositing money.
- Withdrawing money.
- Transferring money between wallets.
- Changing the wallet PIN.
- Validating phone numbers.
- Tracking successful transactions.
- Enforcing daily withdrawal limits.
- Masking phone numbers when displaying wallet information.

## Encapsulation

The wallet's important fields are declared private to prevent direct access from outside the class.

Public methods such as `deposit()`, `withdraw()`, `transfer()` and `changePin()` provide controlled access to the wallet's data.

### Why is there no setBalance() method?

A public `setBalance()` method would allow external code to change the wallet balance directly without performing a valid transaction.

This could lead to incorrect balances and bypass transaction rules.

The balance should therefore only change through controlled methods such as deposit and withdrawal.

### Why is there no getPin() method?

The PIN is confidential information. Providing a public `getPin()` method would expose sensitive wallet information and weaken security.

The PIN should only be used internally to verify transactions.

### Why should the balance not be public?

If the balance were public, any external class could modify it directly. This would violate encapsulation and make it difficult to enforce transaction rules.

## Program Output

```text
===== MOBILE MONEY WALLET TEST =====

1. Valid deposit:
true

2. Invalid deposit:
false

3. Withdrawal with wrong PIN:
false

4. Successful withdrawal:
true

5. Transfer to another wallet:
true

6. Withdrawal larger than balance:
false

7. Withdrawal exceeding daily limit:
false

8. Change PIN:
true

9. Invalid phone number:
Error caught: Phone number must be 10 digits starting with 0.

===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 5000.00
Kwame Asante (055****543): GHS 2000.00

Transactions in wallet 1: 3
Transactions in wallet 2: 1
```

---

# Question 2: Inheritance – Transport Fares

## Description

This question demonstrates inheritance by creating a transport fare system.

A parent class called `Vehicle` contains common vehicle information and behaviours. Other vehicle classes inherit from it.

The classes include:

- `Vehicle`
- `Trotro`
- `Taxi`
- `IntercityBus`
- `VipBus`
- `VehicleTest`

## Class Hierarchy

```text
                 Vehicle
                    |
       -----------------------------
       |             |             |
     Trotro        Taxi       IntercityBus
                                  |
                                VipBus
```

The subclasses inherit common properties and methods from the parent class while providing their own specific implementations.

## Use of the final Keyword

The `getRegistrationNumber()` method in the parent class is declared `final`.

This prevents subclasses from overriding the method.

When an attempt is made to override a final method, the Java compiler reports an error because final methods cannot be overridden.

## Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
20 km Fare: GHS 21.00

Reg: GW-5678-24 | Capacity: 4 | A/C: Yes
20 km Fare: GHS 48.00

Reg: AS-9012-24 | Capacity: 4 | A/C: No
20 km Fare: GHS 40.00

Reg: GT-3456-24 | Capacity: 45 | Company: STC | Type: Intercity Bus
20 km Fare: GHS 55.00

Reg: GE-7890-24 | Capacity: 35 | Company: VIP Jeoun | Type: Intercity Bus | VIP Wi-Fi: Yes
20 km Fare: GHS 105.00

Bus Reg: GT-3456-24 | Operated by: STC
```

---

# Question 3: Polymorphism – Staff Payroll System

## Description

This question demonstrates polymorphism through a staff payroll system.

The program uses a parent class called `Employee` and different employee subclasses.

The employee types include:

- `Employee`
- `HourlyEmployee`
- `CommissionEmployee`
- `Intern`
- `Payroll`
- `PayrollTest`

Each employee type calculates its pay differently.

## Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading.
Compile-time polymorphism is demonstrated through method overloading.

The calculateBonus() method has different parameter lists, allowing different bonus calculations to be performed.

The compiler determines which overloaded method to call based on the arguments supplied.

Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The subclasses override methods such as calculatePay() to provide their own implementations.

An Employee reference can point to an object of a subclass. When an overridden method is called, Java executes the implementation belonging to the actual object.

Why use an Employee[] array?

An Employee[] array allows different employee subclasses to be stored together using their common parent type.

This makes it possible to process all employees using one collection while Java automatically calls the correct overridden method for each employee.

Program Output

======================================
       STAFF PAYROLL SYSTEM
======================================

EMPLOYEE DETAILS:
ID: ST001 | Name: Kwame Mensah | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Ama Serwaa | Role: Hourly | Pay: GHS 3800.00
ID: ST003 | Name: Kofi Asare | Role: Commission | Pay: GHS 5500.00
ID: ST004 | Name: Abena Owusu | Role: Intern | Pay: GHS 1200.00

TOTAL PAYROLL:
GHS 15500.00

BONUS CALCULATIONS:
10% Bonus for Kwame Mensah: GHS 500.00
15% Bonus for Ama Serwaa: GHS 570.00

EMPLOYEE DESCRIPTIONS:
Kwame Mensah is on a fixed amount of GHS 5000.00.
Ama Serwaa worked 180.0 hours.
Kofi Asare made sales worth GHS 50000.00.
Abena Owusu is on a fixed amount of GHS 1200.00.

======================================
       END OF PAYROLL REPORT
======================================

Question 4: Abstraction – Notification System

Description

This question demonstrates abstraction by developing a notification system that supports different notification channels.

The system uses an abstract parent class called Notification and an interface called Schedulable.

The notification types include:

Notification

SmsNotification

EmailNotification

PushNotification

Schedulable

NotificationService

NotificationTest

The system supports SMS, email and push notifications.

It also validates recipients, calculates notification costs and schedules notifications.

Abstract Classes

The Notification class is abstract.

It provides a common structure for all notification types while allowing subclasses to implement their own specific notification behaviour.

An abstract class cannot be instantiated directly.

Attempting to create an object using new Notification(...) results in a Java compilation error because abstract classes cannot be instantiated.

Interfaces

The Schedulable interface defines the behaviour required for scheduling notifications.

Classes that implement this interface must provide the required scheduling method.

Difference Between an Abstract Class and an Interface

An abstract class can contain instance variables, constructors, concrete methods and abstract methods.

An interface defines a contract that implementing classes must follow.

In this assignment, the abstract Notification class provides shared notification functionality, while the Schedulable interface defines scheduling behaviour.

Program Output

SENDING NOTIFICATIONS:
Channel: SMS | Recipient: 0241234567 | Message: Your registration was successf... | Cost: GHS 0.05
Channel: SMS | Recipient: 0592923883 | Message: Dear student, this is an impor... | Cost: GHS 0.10
Channel: Email | Recipient: akofei@st.ug.edu.gh | Message: Your examination timetable is ... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have received a new notifi... | Cost: GHS 0.00
FAILED: Invalid recipient for Email notification.

TOTAL NOTIFICATION COST:
GHS 0.15

SCHEDULING NOTIFICATIONS:
SMS scheduled for 2027-01-05 09:00 AM to 0241234567
SMS scheduled for 2027-01-05 09:00 AM to 0592923883
Email scheduled for 2027-01-05 09:00 AM to akofei@st.ug.edu.gh

======================================
   NOTIFICATION TEST COMPLETED
======================================

How to Compile and Run the Programs

Each question must be compiled and executed independently.

Java must be installed on the computer.

Open the VS Code terminal in the project directory and use the following commands.

Question 1

cd q1-encapsulation
javac *.java
java WalletTest

Question 2

cd q2-inheritance
javac *.java
java VehicleTest

Question 3

cd q3-polymorphism
javac *.java
java PayrollTest

Question 4

cd q4-abstraction
javac *.java
java NotificationTest

The cd .. command can be used to return to the main project directory before entering another question folder.

Git Ignore

A .gitignore file is included in the root directory with the following content:

*.class

This prevents compiled Java .class files from being included in Git commits.

AI Tool Declaration

I used ChatGPT as an AI tool during this assignment to help me understand Object-Oriented Programming concepts, interpret compiler errors, troubleshoot problems and prepare project documentation.

I wrote and worked on the Java source code myself. The AI assistance was used as a learning and guidance tool, and I am responsible for understanding the submitted implementation.

Conclusion

This assignment helped me understand and apply the four major principles of Object-Oriented Programming in Java: encapsulation, inheritance, polymorphism and abstraction.

Through the four questions, I gained practical experience in designing classes, protecting data, reusing code through inheritance, implementing polymorphism and using abstract classes and interfaces.

The programs were compiled and tested successfully, demonstrating the required functionality of each question.