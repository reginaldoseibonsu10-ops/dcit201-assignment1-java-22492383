# DCIT 201 Assignment 1 (Java)

- **Name:** REGINALD FIIFI OSEI-BONSU
- **Student ID:** 22492383
- **Repository:** https://github.com/reginaldoseibonsu10-ops/dcit201-assignment1-java-22492383

Requires JDK 17 or newer.

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Withdraw 0: false
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to own wallet: false
Kofi withdraws more than balance: false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's phone number: 0241234567
Ama Mensah balance: 7190.0, transactions: 4
Kofi Boateng balance: 300.0, transactions: 1
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### Answers

There is no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check the rules first. There is no getPin() because the PIN is secret, so no other code should be able to read it. If balance were public, any code could set it to any amount, even a negative one, without a PIN or the daily limit being checked.


## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Trotro -> Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
  Fare for 20 km: GHS 19.00
Taxi -> Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 42.00
IntercityBus -> Reg: AS-9012-22 | Capacity: 50 | Company: STC
  Fare for 20 km: GHS 50.00
VipBus -> Reg: GW-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00
Reg: GN-1111-21 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 35.00
AS-9012-22 belongs to STC and seats 50
```

### Answers

Class hierarchy:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives:

```
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final

```

The error happens because getRegistrationNumber() is declared final in Vehicle, so subclasses such as Taxi are not allowed to override it.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Akua Owusu | Salaried | GHS 4000.00
H002 | Kwame Asante | Hourly | GHS 3500.00
C003 | Esi Quaye | Commission | GHS 3500.00
I004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 12200.00
Default bonus (10%) for Akua Owusu: GHS 400.00
Bonus at 15% for Akua Owusu (S001): GHS 600.00
Akua Owusu is on a fixed amount
Kwame Asante worked 170.0 hours
Esi Quaye sold GHS 30000.00
Yaw Darko is on a fixed amount
H005 | Abena Ofori | Hourly | GHS 3200.00
```

### Answers

The two calculateBonus methods show compile-time polymorphism (overloading), because Java chooses between them from the arguments before the program runs. The overridden getRole() and calculatePay() methods show run-time polymorphism. Each employee prints the correct role although the array is Employee[], because Java looks at the actual object while the program runs and uses that class's method.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lab starts at 2pm. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your assignment has been recei... (GHS 0.00)
Push to tok_abc123456: Results are out. (GHS 0.00)
FAILED: invalid SMS recipient 12345
FAILED: invalid Email recipient kofi.ug@edu
FAILED: invalid Push recipient tok_123
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

### Answers

`new Notification(...)` in `main` gives:

```
java: Notification is abstract; cannot be instantiated

```

The error happens because Notification is abstract, so no object can be created from it directly. It is an abstract class because all notifications share fields and code, such as recipient, message and send(). Schedulable is an interface because it is an extra ability that only some notifications have: SMS and email can be scheduled, but push cannot.

## AI tool statement

I used Claude, an AI tool. I wrote the classes and interface myself and asked Claude to help find and fix my errors.I realized i made lots of mistakes so it assisted me with some of the codes correctly. I ran and tested the programs and pushed the work to GitHub with its step-by-step guidance.
