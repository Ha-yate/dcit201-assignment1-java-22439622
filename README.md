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




### Question 3 — Polymorphism
[Write in your own words: which parts of your code show compile-time polymorphism (hint: overloaded methods) vs run-time polymorphism (hint: overridden methods called through a parent-type reference). Explain why each employee prints its correct role even though the array type is Employee[].]

### Question 4 — Abstraction
[Try `new Notification(...)` in a test's main method, paste the real compiler error, explain it. Explain why Notification is abstract while Schedulable is an interface.]

## AI Tool Usage

I used an AI assistant (Claude) to have Java OOP concepts explained to me, and explanations of what each method needed to do, and to help debug compiler errors in my code. I wrote all the actual class and test code myself.
