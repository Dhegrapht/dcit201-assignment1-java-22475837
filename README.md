# DCIT 201 Assignment 1 — Object-Oriented Programming in Java

**Name:** Adjei Degraft
**Student ID:** 22475837
**Repository:** https://github.com/Dhegrapht/dcit201-assignment1-java-22475837

## How to run each question

Each question folder is self-contained — no package statements, just compile and run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

```
cd q2-inheritance
javac *.java
java VehicleTest
```

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

```
cd q4-abstraction
javac *.java
java NotificationTest
```

## Q1 — Encapsulation (MoMoWallet) output

```
Valid deposit of 6000: true
Invalid deposit of -50: false
Withdraw 100 with wrong PIN: false
Withdraw 1000 with correct PIN: true
Transfer 500 to wallet2: true
Withdraw 10000 (more than balance): false
Withdraw 4000 (breaks daily limit): false
Change PIN 1234 -> 4321: true
Caught expected error: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 4500.00
Kwame Boateng (020****543): GHS 500.00
```

**README answer:** `MoMoWallet` has no `setBalance()` because every change to the balance must happen through a method that enforces a rule — a minimum amount, a correct PIN, enough funds, or the daily limit. A direct setter would let any code set the balance to any value, bypassing every one of those checks completely. There is no `getPin()` because the PIN is a secret used only internally to confirm the owner's identity for `withdraw()` and `changePin()`; exposing it would let any code holding a reference to the wallet read the PIN and act as the owner elsewhere. If `balance` were public, any part of the program could write `wallet.balance = 999999;` directly — no transaction count update, no respecting the daily limit, no way to stop a bug or malicious code from creating money out of nowhere or wiping out an account instantly.

## Q2 — Inheritance (Transport Fares) output

```
Reg: GT-1234-24 | Capacity: 15 | Route: Circle - Achimota
Fare for 20km: 18.0

Reg: GT-5678-24 | Capacity: 4 | A/C: true
Fare for 20km: 42.0

Reg: GT-9012-24 | Capacity: 45 | Company: VIP Transport
Fare for 20km: 50.0

Reg: GT-3456-24 | Capacity: 40 | Company: STC | WiFi: true
Fare for 20km: 82.5
```

**Class hierarchy:**

```
Vehicle
 ├── Trotro
 ├── Taxi
 └── IntercityBus
       └── VipBus
```

**README answer:** Attempting to override `getRegistrationNumber()` in `Taxi` gives this compiler error:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() { return "test"; }
              ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `public final` in `Vehicle`. The `final` keyword on a method means no subclass is allowed to override it — a vehicle's registration number logic is considered a locked, core piece of identity that inheritance should never be able to change. Java enforces this at compile time rather than letting it slip through to runtime.

## Q3 — Polymorphism (Staff Payroll) output

```
E001 - Kofi Owusu - Salaried - GHS 3500.00
E002 - Abena Serwaa - Hourly - GHS 4750.00
E003 - Yaw Darko - Commission - GHS 2500.00
E004 - Efua Asante - Intern - GHS 1200.00

Total payroll: GHS 11950.00
Bonus (default 10%) for Abena Serwaa: GHS 475.00
Bonus (15%) for Abena Serwaa: GHS 712.50

Kofi Owusu is on a fixed amount
Abena Serwaa worked 180.0 hours
Yaw Darko sold GHS 20000.00
Efua Asante is on a fixed amount
```

**README answer:** Compile-time polymorphism (overloading) appears in `Payroll`'s two `calculateBonus()` methods — `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` share a name but differ in parameters, and the compiler picks which one to call based on the arguments at the call site, before the program runs. Runtime polymorphism (overriding) appears every time `calculatePay()` and `getRole()` are called — `HourlyEmployee`, `CommissionEmployee`, and `Intern` each override these differently, and the JVM decides which version to run based on the object's actual type at runtime, not the declared variable type. Even though the array is declared `Employee[]`, each slot still points to a real `HourlyEmployee`/`CommissionEmployee`/`Intern` object in memory — Java always dispatches to the overridden version belonging to the object's real class. That's why `toString()` (which calls `getRole()` and `calculatePay()` internally) always prints the correct role for every employee, even though the loop variable is just typed as `Employee`.

## Q4 — Abstraction (Student Notification Service) output

```
[SMS] To: 0241234567 | Message: Your assignment is due tomorro... | Cost: GHS 0.05
[Email] To: student@university.edu.gh | Message: Please check your grades on Sa... | Cost: GHS 0.00
[Push] To: tok_abc123456789 | Message: You have a new notice. | Cost: GHS 0.00
Failed to send SMS notification: invalid recipient 12345
[SMS] To: 0209876543 | Message: This is a very long SMS messag... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

SMS to 0241234567 scheduled for 2026-12-24 09:00
Email to student@university.edu.gh scheduled for 2026-12-24 09:00
SMS to 0209876543 scheduled for 2026-12-24 09:00
```

**README answer:** Attempting `new Notification("x", "y")` gives this compiler error:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
         Notification n = new Notification("x", "y");
                          ^
1 error
```

`Notification` is declared `abstract` because it's deliberately incomplete — it defines the shared fields and the final `send()` logic, but leaves `getChannel()`, `isValidRecipient()`, and `getCost()` unimplemented, since those depend entirely on the specific channel. It wouldn't make sense to create a bare "Notification" that isn't actually SMS, Email, or Push, so Java refuses to instantiate it directly. `Schedulable` is an interface rather than an abstract class because it describes a capability unrelated to being a `Notification` — a contract that unrelated classes could implement. Since Java allows only single class inheritance but multiple interfaces, making it an interface lets `SmsNotification` and `EmailNotification` extend `Notification` **and** implement `Schedulable` at the same time, which wouldn't be possible if `Schedulable` were another abstract class.

## AI tool use

I used Claude (Anthropic) throughout this assignment — for explanations of each OOP concept being tested, help designing and writing the class implementations for all four questions, and debugging compiler errors as they came up. I compiled, ran, and reviewed all the code myself and can explain every line.