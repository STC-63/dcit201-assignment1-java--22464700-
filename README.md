# dcit201-assignment1-java--22464700-
a. Twum Caleb Samuel- 22464700


b. https://github.com/STC-63/dcit201-assignment1-java--22464700-.git


c. Encapsulation:
run cd q1-encapsulation in the teminal to make sure you're in the right folder then run javac MoMoWallet.java.


d. Output(Encapsulation) java WalletTest
 javac *.java         
>> java WalletTest
Valid deposit: true
Deposit of 0: false
Wrong PIN: false
Good withdrawal: true
Transfer to Caleb: true
Transfer to self: false
Transfer to null: false
More than balance: false
Over daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN, valid: true
Caught: Invalid phone number. It must be a 10-digit number.
Esther Mensah (024****567): GHS 7200.00
Caleb Boateng (020****543): GHS 300.00

e. Question 1: Encapsulation
The is no setBalance() because  all changes to the balance should be made via deposit(), withdraw() and transfer(). All of these methods apply various checks before allowing the balance to change. If there were a simple setter, then any other class could change the balance to whatever it wished, ignoring all the checks. 
Similarly, there is no getPin() method, as this would reveal the PIN. The class applies its own checks on the PIN supplied, so there is no need for external classes to access it. 
If balance were a public field, then other code could simply assign an arbitrarily large (or negative) number to wallet.balance. It would ignore the need for a valid PIN, the maximum amount per day, and the maximum number of transactions. 


## Question 2: Inheritance

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
(javac *.java
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error)
```

The compiler rejects this because getRegistrationNumber() is declared final
in Vehicle. A final method cannot be overridden by any subclass. This makes
sure no vehicle type can change how its registration number is reported.

 ## Question 3: Polymorphism

### Compile-time polymorphism
Payroll has two calculateBonus methods with the same name but different
parameters: calculateBonus(Employee e) and
calculateBonus(Employee e, double percent). This is overloading. The compiler
chooses which one to call from the arguments.

### Run-time polymorphism
HourlyEmployee and CommissionEmployee override calculatePay() and getRole(),
and Intern overrides getRole(). This is overriding. Java chooses the method
while the program runs. It happens in toString() and totalPayroll().

### Why each employee prints the correct role
The array type Employee[] only controls which methods the code is allowed to
call. Each element still refers to its real object, such as an Intern. When
getRole() is called, Java runs the version belonging to that real object.



## Question 4: Abstraction

### Trying new Notification(...)

```
(javac *.java
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Test");
        ^
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        new Notification("0241234567", "Test");
        ^
2 errors)
```

Notification is abstract, so Java will not create an object of it. Its methods
getChannel(), isValidRecipient() and getCost() have no body. Only a subclass
that writes them can be created.

### Abstract class and interface
Notification is an abstract class because every channel shares data (recipient
and message) and code (the getters and send()).

Schedulable is an interface because it only describes an ability. SMS and email
can be scheduled but push cannot. A class can extend only one class, but it can
implement interfaces as well.