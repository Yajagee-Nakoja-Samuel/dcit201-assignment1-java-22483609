DCIT 201 Assignment 1

Name: Yajagee Nakoja Samuel Student ID: 22483609 Repository: https://github.com/Yajagee-Nakoja-Samuel/dcit201-assignment1-java-22483609

Question 1: Encapsulation
How to run
cd q1-encapsulation
javac *.java
java WalletTest

Output
Deposit 500: true
Deposit -20: false
Wrong PIN: false
Withdraw 100: true
Withdraw 1000: false
Transfer 50: true
Ama: 350.0
Kojo: 50.0
Change PIN: true
Deposit 6000: true
Break daily limit: false
Ama Mensah (024****567): GHS 6350.00
Kojo Boateng (055****567): GHS 50.00
Caught: Invalid phone number
Explanation

There is no setBalance() because anyone could set any amount and skip the rules. The balance should only change through deposit, withdraw and transfer. There is no getPin() because the PIN is secret. Other code could read it and use it. If balance were public, someone could write ama.balance = 1000000; or make it negative, without a PIN, a daily limit or a transaction being counted.

Question 2: Inheritance
How to run
cd q2-inheritance
javac *.java
java VehicleTest
Output
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 90.00

class hierachy 
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Compiler error
.\Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
getRegistrationNumber() is final in Vehicle, so a subclass cannot override it.


Question 3: Polymorphism
How to run
cd q3-polymorphism
javac *.java
java PayrollTest
output
S001 | Ama Mensah | Salaried | GHS 4000.00
S002 | Kojo Boateng | Hourly | GHS 3500.00
S003 | Efua Owusu | Commission | GHS 2500.00
S004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Ama Mensah is on a fixed amount
Kojo Boateng worked 170.0 hours
Efua Owusu sold GHS 10000.00
Yaw Asante is on a fixed amount

explanation
Compile-time polymorphism: the two calculateBonus methods in Payroll are overloaded. Java chooses one from the arguments when the code is compiled. Run-time polymorphism: the subclasses override calculatePay() and getRole(). The array type is Employee[], but each element is still its own kind of object, so Java runs that object's method while the program is running.


Question 4: Abstraction
How to run
cd q4-abstraction
javac *.java
java NotificationTest

output
[SMS] to 0241234567: "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." (Cost: GHS 0.10)
[Email] to student@ug.edu.gh: "Exam timetable is out." (Cost: GHS 0.00)
[Push] to tok_device_987654: "New lecture slides uploaded." (Cost: GHS 0.00)
[SMS] FAILED: invalid recipient '12345'
Total cost: GHS 0.10
--- Scheduling ---
Scheduled SMS to 0241234567 for 2026-12-30 09:00
Scheduled Email to student@ug.edu.gh for 2026-12-30 09:00

compiler error
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error

Notification is abstract: some of its methods have no body, so no object can be made from it.

Why an abstract class and an interface

Notification is an abstract class because all notifications share fields, a constructor, getters and the send() method. Schedulable is an interface because it is only an ability that some notifications have (SMS and email) and others do not (push).


i used AI particularly claude it helped me fix errors and guided me through VS Code, Git and GitHub. I ran the programs on my own computer.