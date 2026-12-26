# DCIT 201: Programming I - Assignment 1

- **Full Name:** Emmanuel Asiamah Essel
- **Student ID:** 22476514
- **Repository Link:** https://github.com/emmanuelasiamahessel-stack/dcit201-assignment1-java-22476514.git

---

## How to Run Each Question

Open a terminal in the root directory of the repository and run the commands for each folder:

### Question 1: Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2: Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3: Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4: Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Program Outputs

### Question 1 Output
```text
Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Valid withdraw (1500): true
Transfer to Kwame (2000): true
Transfer to self: false
Withdraw > balance (5000): false
Withdraw breaks daily limit (2000): false
Change PIN (wrong old): false
Change PIN (valid): true
Withdraw with new PIN (100): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

--- Final Wallet States ---
Ama Mensah (024****567): GHS 2400.00 | Transactions: 4
Kwame Boateng (055****543): GHS 2000.00 | Transactions: 1
```

### Question 2 Output
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20km Fare: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 48.00
Reg: GT-9012-22 | Capacity: 45 | Company: STC | 20km Fare: GHS 60.00
Reg: GE-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 105.00
```

### Question 3 Output
```text
--- Staff List ---
[EMP001] Abena Osei (Salaried) - Pay: GHS 4500.00
[EMP002] Kofi Mensah (Hourly) - Pay: GHS 4375.00
[EMP003] Yaw Asante (Commission) - Pay: GHS 3500.00
[EMP004] Esi Appiah (Intern) - Pay: GHS 1200.00

Total Payroll: GHS 13575.00
Default Bonus (10%) for Abena Osei: GHS 450.00
Custom Bonus (15%) for Abena Osei: GHS 675.00

--- Descriptions ---
Abena Osei is on a fixed amount.
Kofi Mensah worked 170.0 hours.
Yaw Asante made GHS 30000.00 in sales.
Esi Appiah is on a fixed amount.
```

### Question 4 Output
```text
--- Sending All Notifications ---
[SMS] To: 0241234567 | Msg: Reminder: DCIT 201 Assignment ... | Cost: GHS 0.10
[Email] To: student@ug.edu.gh | Msg: Your exam timetable has been p... | Cost: GHS 0.00
[Push] To: tok_9876543210ab | Msg: New lecture slides uploaded. | Cost: GHS 0.00
[SMS] Failed: Invalid recipient (02412)
Total Cost of Valid Notifications: GHS 0.10

--- Scheduling Valid Schedulable Notifications ---
[SMS] Scheduled to 0241234567 at 2026-12-25 09:00
[Email] Scheduled to student@ug.edu.gh at 2026-12-25 09:00
```

---

## README Questions & Answers

### Question 1: Encapsulation
**Why does the class have no `setBalance()` and no `getPin()`, and what could go wrong if `balance` were public?**
- **No `setBalance()`:** Allowing external code to directly overwrite the balance bypasses business rules such as verifying the PIN, enforcing the `DAILY_LIMIT` of GHS 5000.0, rejecting negative amounts, and incrementing `transactionCount`.
- **No `getPin()`:** Exposing the PIN through a getter compromises account security, allowing any external code to read the user's secret PIN and authorize fraudulent withdrawals or transfers.
- **If `balance` were public:** Any external code could set `wallet.balance = -500.0` or `wallet.balance = 1000000.0` without depositing money, deducting funds, or recording transactions, leading to data corruption and financial loss.

### Question 2: Inheritance
**Class Hierarchy Diagram:**
```text
           Vehicle
         /    |    \
        /     |     \
   Trotro   Taxi   IntercityBus
                        |
                     VipBus
```

**Compiler Error when overriding `getRegistrationNumber()` in `Taxi`:**
```text
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
**Explanation:** In `Vehicle`, `getRegistrationNumber()` is declared with the `final` keyword (`public final String getRegistrationNumber()`). In Java, a `final` method cannot be overridden by any subclass, ensuring that a vehicle's registration number behavior remains consistent and cannot be altered down the inheritance chain.

### Question 3: Polymorphism
**Compile-time vs. Run-time Polymorphism:**
- **Compile-time Polymorphism (Method Overloading):** Demonstrated in `Payroll` with the two overloaded `calculateBonus` methods: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler resolves which method to call based on the number and types of arguments passed at compile time.
- **Run-time Polymorphism (Method Overriding & Dynamic Dispatch):** Demonstrated when `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee`, and `Intern`, and invoked inside `Employee.toString()` and `Payroll.totalPayroll(Employee[] staff)`.

**Why each employee prints the correct role despite the `Employee[]` array type:**
Although the array reference type is `Employee[]`, each element holds an actual runtime instance of a specific subclass (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`). Through **dynamic method dispatch**, the JVM determines the actual object type at runtime and invokes that subclass's overridden `getRole()` and `calculatePay()` methods rather than the base class versions.

### Question 4: Abstraction
**Compiler Error when calling `new Notification(...)` in `main`:**
```text
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```
**Explanation:** `Notification` is declared as an `abstract` class because it represents an incomplete general concept with unimplemented abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`). Java prevents direct instantiation of abstract classes; only concrete subclasses that provide implementations for all abstract methods can be instantiated.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**
- **`Notification` is an abstract class** because all notifications share common state (`recipient` and `message` fields), constructor initialization, and shared template behavior (`send()`). An abstract class allows code reuse of fields and concrete methods across closely related classes (`SmsNotification`, `EmailNotification`, `PushNotification`).
- **`Schedulable` is an interface** because scheduling is an optional capability ("can-do" behavior) rather than a core identity ("is-a" relationship). SMS and Email notifications support scheduling, while Push notifications do not. Using an interface allows classes to opt into scheduling without forcing all notifications to implement it.

---


## AI Tool Usage Statement
I used an AI assistant to help write and structure the Java classes, resolve syntax and VS Code workspace issues, and organize this README. I reviewed, compiled, tested, and verified every line of code myself to ensure I understand how it works.


