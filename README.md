# DCIT 201 Assignment 1 — Object-Oriented Programming Principles in Java

**Name:** Mohammed Mubarak Abdul-Nasir
**Student ID:** 22439622
**Repository:** https://github.com/Ha-yate/dcit201-assignment1-java-22439622

### Question 1 — Encapsulation
cd q1-encapsulation
javac *.java
java WalletTest


### Question 2 — Inheritance
cd q2-inheritance
javac *.java
java VehicleTest

### Question 3 — Polymorphism

cd q3-polymorphism
javac *.java
java PayrollTest


### Question 4 — Abstraction

cd q4-abstraction
javac *.java
java NotificationTest


## Output

### Question 1

Valid deposit: true
Invalid deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer: true
Withdraw more than balance: false
Withdraw over daily limit: false
Change PIN: true
Caught invalid phone number: Invalid phone number
Ama Mensah (024567): GHS 9700.00
Kojo Owusu (020543): GHS 100.00


### Question 2

Reg: GT-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20km: GHS 18.00

Reg: GR-5678-23 | Capacity: 4 | A/C: true
Fare for 20km: GHS 39.60

Reg: GW-9012-22 | Capacity: 45 | Company: VIP Transport
Fare for 20km: GHS 45.00

Reg: GN-3456-21 | Capacity: 50 | Company: STC | WiFi: true
Fare for 20km: GHS 75.00


### Question 3

[paste your PayrollTest output here once written]


### Question 4

[paste your NotificationTest output here once written]


## In Your README Answers

### Question 1 — Encapsulation
No setBalance() — because every rule about money (minimum deposit amount, PIN check on withdrawal, daily limit, can't go negative) lives inside deposit()/withdraw()/transfer(). A setter would let anyone skip all of that and just assign any number directly.
No getPin() — the PIN only ever needs to be checked (does this match?), never read out. There's no legitimate reason to hand it back to whoever's calling the class, and doing so would let the PIN leak out to be logged, displayed, or misused.
If balance were public — anyone with a reference to the wallet could write wallet.balance = 50000; directly: no deposit record, no transaction count, no daily-limit tracking, possibly a negative balance, money appearing from nowhere. All the "safety rules" the class is built around would become optional rather than guaranteed.

### Question 2 — Inheritance

**Class hierarchy:**

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus




Question 3: Polymorphism (Staff Payroll)
How to compile and run
bash
cd q3-polymorphism
javac *.java
java PayrollTest
Compile-time vs run-time polymorphism

Compile-time polymorphism — the two calculateBonus methods in Payroll are overloaded (calculateBonus(Employee e) and calculateBonus(Employee e, double percent)). The compiler decides which one to call based on the number of arguments supplied, at compile time.

Run-time polymorphism — calculatePay() and getRole() are overridden in each subclass (HourlyEmployee, CommissionEmployee, Intern). Employee.toString() calls calculatePay() and getRole() on this, and since these are non-final instance methods, Java resolves the actual method call at runtime based on the object's real class, not the variable's declared type.

Why each employee prints the correct role even though the array type is Employee[]: the array's declared type only controls what the compiler allows you to call (type-checking) — it has no effect on what code actually runs. Java uses dynamic method dispatch: at runtime, the JVM looks at the real object behind each reference and invokes that object's own version of the method. So staff[1].getRole() returns "Hourly" even though staff is declared as Employee[], because the JVM is dispatching based on the actual object (a HourlyEmployee), not the array's type.

Test coverage

PayrollTest.java creates one of each employee type (Employee, HourlyEmployee, CommissionEmployee, Intern), prints each one via toString(), prints the total payroll, demonstrates both overloaded calculateBonus() methods on the same employee, and calls describe() on every employee to show the instanceof pattern matching in action.

Question 4: Abstraction (Student Notification Service)
How to compile and run
bash
cd q4-abstraction
javac *.java
java NotificationTest
Trying to instantiate an abstract class

Attempting new Notification("0244123456", "test") in main produces:

NotificationTest.java:XX: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0244123456", "test");
                          ^
1 error

This happens because Notification declares abstract methods (getChannel(), isValidRecipient(), getCost()) with no method bodies. If Java allowed an instance of Notification to be created, calling one of those methods would have no actual code to execute. The compiler therefore refuses to create an instance of any class with unimplemented abstract methods — only a subclass that provides concrete implementations for all of them can be instantiated.

Why Notification is an abstract class but Schedulable is an interface

Notification is an abstract class because its subclasses share real state (recipient, message) and a complete, reusable method (send(), declared final so it can't be overridden), while still leaving channel-specific behavior abstract. This fits an "is-a" relationship — every SmsNotification IS-A Notification.

Schedulable is an interface because scheduling is an optional capability, not a core identity. PushNotification extends Notification but does not implement Schedulable, since push notifications can't be scheduled. Interfaces express a "can-do" capability that only some classes opt into, and since Java only supports single class inheritance, using an interface here keeps the design flexible without forcing every Notification subtype to support scheduling.

Test coverage

NotificationTest.java adds one of each notification type (SmsNotification, EmailNotification, PushNotification), one SMS with an invalid recipient (to show the failure case), and one SMS longer than 160 characters (to show multi-segment cost calculation). It then calls sendAll() (printing each result and the total cost of valid notifications) and scheduleAll() (scheduling only the valid, Schedulable notifications).
I used an AI assistant (Claude) to have Java OOP concepts explained to me, to get explanations of what each method needed to do, and to help debug compiler errors in my code. I wrote all the actual class and test code myself.
