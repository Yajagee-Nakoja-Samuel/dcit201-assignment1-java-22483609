# DCIT 201 Assignment 1

Name: Yajagee Nakoja Samuel
Student ID: 22483609
Repository: https://github.com/Yajagee-Nakoja-Samuel/dcit201-assignment1-java-22483609

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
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
```

### Explanation
There is no setBalance() because anyone could set any amount and skip the rules.
The balance should only change through deposit, withdraw and transfer.
There is no getPin() because the PIN is secret. Other code could read it and use it.
If balance were public, someone could write ama.balance = 1000000; or make it negative,
without a PIN, a daily limit or a transaction being counted.

## Use of AI
I used Claude (an AI tool by Anthropic). It  helped me fix errors and guided me through
VS Code, Git and GitHub. I ran and tested the program on my own computer.