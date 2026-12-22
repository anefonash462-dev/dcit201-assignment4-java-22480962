# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Full name:** Anefo Nash
**Student ID:** 22480962
**Repository:** https://github.com/Anefo-Nash/dcit201-assignment1-java-22480962

---

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
--- Deposits ---
Valid deposit of 2000 into Ama: true
Invalid deposit of -50 into Ama: false
Invalid deposit of 0 into Ama: false

--- Withdrawals ---
Withdraw 100 with wrong PIN: false
Withdraw 300 with correct PIN: true
Withdraw 5000 (more than balance): false

--- Transfer ---
Ama sends 500 to Kofi: true
Transfer to null receiver: false
Transfer to herself: false
Transfer with wrong PIN: false

--- PIN change ---
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Old PIN no longer works: false
New PIN works: true

--- Daily limit ---
Withdraw 4000 (total 4810, within limit): true
Withdraw 500 (total 5310, breaks limit): false
Withdraw 190 (total 5000, exactly the limit): true
Withdraw 1 more (total 5001, breaks limit): false

--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits

--- Final state ---
Ama Mensah (024****567): GHS 7000.00
Kofi Boateng (055****543): GHS 500.00
Ama transactions: 7
Kofi transactions: 1
```

### In your README

**Why there is no setBalance() and no getPin()**

A setBalance() method would let any code set the balance to any number
it likes, skipping the rules in deposit(), withdraw() and transfer().
Money could appear or disappear with no PIN check, no daily limit and
no transaction count. Every change to the balance has to go through
those methods so the rules always run.

There is no getPin() because anything that can read the PIN can use it.
The PIN stays private, and the class only compares a PIN attempt
against it inside the class (pinMatches). It is never shown to outside code.

**What could go wrong if balance were public**

Any class could write `wallet.balance = 1000000;` and the wallet could
not stop it. Someone could also set a negative balance, or change it
without a PIN and without the daily limit being updated. If the balance
looked wrong, a bug could be in any line of code anywhere, so it would
be very hard to find. With a private balance, the only code that can
change it is inside MoMoWallet, so there is one place to check.

---

## Question 2: Inheritance (Transport Fares)

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Fares for a 20.0 km trip
------------------------------
Reg: GR-0001-24 | Capacity: 10
Fare: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare: GHS 19.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare: GHS 48.00

Reg: GR-5679-24 | Capacity: 4 | A/C: No
Fare: GHS 40.00

Reg: AS-2020-24 | Capacity: 60 | Company: OA Travel
Fare: GHS 80.00

Reg: AS-3030-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
Fare: GHS 120.00
```

### In your README

**Class hierarchy**

```
Vehicle
 |-- Trotro
 |-- Taxi
 |-- IntercityBus
      |-- VipBus
```

**Overriding getRegistrationNumber() in Taxi**

I added this method to Taxi:

```java
@Override
public String getRegistrationNumber() {
    return "HACKED";
}
```

The compiler gave this error:

```
Taxi.java:20: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

Explanation: in Vehicle, getRegistrationNumber() is declared `final`.
A final method cannot be overridden by any subclass. I did this on
purpose so that no vehicle type can change how its registration number
is read, which keeps that identifier trustworthy. The error is found at
compile time, so the program does not even build.

---

## Question 3: Polymorphism (Staff Payroll)

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

(This needs Java 16 or newer, because `describe()` uses pattern matching with `instanceof`.)

### Output

```
--- Staff ---
S001 | Kwame Asare | Salaried | GHS 4500.00
S002 | Efua Owusu | Hourly | GHS 3800.00
S003 | Yaw Darko | Commission | GHS 4500.00
S004 | Abena Sarpong | Intern | GHS 1200.00

--- Total payroll ---
GHS 14000.00

--- Bonus for Kwame Asare ---
Default (10%): GHS 450.00
Custom (15%): GHS 675.00

--- describe() ---
Kwame Asare is on a fixed amount
Efua Owusu worked 180.0 hours
Yaw Darko sold GHS 50000.00
Abena Sarpong is on a fixed amount
```

### In your README

**Compile-time polymorphism**

The two calculateBonus() methods in Payroll are overloaded: same name,
different parameter lists (`calculateBonus(Employee e)` and
`calculateBonus(Employee e, double percent)`). The compiler looks at the
arguments in each call and decides which method to use before the
program runs.

**Run-time polymorphism**

calculatePay(), getRole() and toString() are overridden in the
subclasses. When the code calls `e.calculatePay()` or `e.getRole()` on
an Employee variable, Java decides which version to run while the
program is running, based on the real object that variable refers to.
This is used in `totalPayroll()`, in the loop in PayrollTest, and
inside Employee's toString().

**Why each employee prints the correct role even though the array type is Employee[]**

The array type only says what kind of reference each slot holds. Each
slot actually holds a Hourly, Commission or Intern object, and every
object knows its own class. When getRole() is called, the JVM checks
the real class of the object (dynamic dispatch) and runs that class's
version of the method, not Employee's. That is also why Employee's
toString() prints the right role and pay for every subclass: it calls
getRole() and calculatePay() instead of using the fields.

---

## Question 4: Abstraction (Student Notification Service)

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

(This needs Java 16 or newer, because `scheduleAll()` uses pattern matching with `instanceof`.)

### Output

```
Long SMS length: 255 characters

--- sendAll() ---
SENT [SMS] to 0241234567 | "Lectures resume on Monday." | Cost: GHS 0.05
SENT [EMAIL] to ama.mensah@st.ug.edu.gh | "Your results are ready." | Cost: GHS 0.00
SENT [PUSH] to tok_8f3a9c2b1d77 | "New message from the registry." | Cost: GHS 0.00
SENT [SMS] to 0559876543 | "Please check the student porta..." | Cost: GHS 0.10
FAILED [SMS]: invalid recipient '12345'
FAILED [EMAIL]: invalid recipient 'not-an-email'
FAILED [PUSH]: invalid recipient 'abc'

Total cost of valid notifications: GHS 0.15

--- scheduleAll() ---
SMS to 0241234567 scheduled for 2026-12-22 08:00
EMAIL to ama.mensah@st.ug.edu.gh scheduled for 2026-12-22 08:00
SMS to 0559876543 scheduled for 2026-12-22 08:00
Scheduled: 3
```

### In your README

**Trying new Notification(...) in main**

I wrote this in main:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```
TryAbstract.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

Explanation: Notification is declared `abstract`, and it has abstract
methods (getChannel(), isValidRecipient() and getCost()) with no body.
An object of it would not know how to do those things, so Java does not
allow `new` on an abstract class. I can only create objects of concrete
subclasses (SmsNotification, EmailNotification, PushNotification) that
fill in every abstract method. I can still use Notification as a
variable or list type, which is how NotificationService works.

**Why Notification is an abstract class and Schedulable is an interface**

Notification is a real kind of thing that all channels are. It holds
shared state (the private final recipient and message) and shared code
(the final send() method that does the same steps for every channel),
and only the channel-specific parts are left abstract. An interface
cannot hold that state, and every notification has these fields, so an
abstract class fits. A subclass can also extend only one class, which is
fine because each notification is only one kind.

Schedulable is an ability that only some notifications have, not a kind
of notification. SMS and email can be scheduled but push cannot. An
interface lets a class add that ability without being forced into the
class hierarchy, and a class can implement several interfaces.
NotificationService can then ask `n instanceof Schedulable` to find the
ones that can be scheduled.

---

## AI tool statement

I used Cloude an AI assistance to assist me with the code. I then reviewed the code tested it and made sure I can explain every line. 