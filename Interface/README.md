# Java Interface – Complete Notes (Day 36 to Day 39)

Simple notes with code, diagrams and interview questions.
Topics: Interface, default / static / private methods, Functional Interface, Lambda, Marker Interface, Cloning, Serialization.

## Contents

1. [Class recap](#1-class-recap)
2. [What is an Interface?](#2-what-is-an-interface)
3. [Java 7 rules](#3-java-7-rules)
4. [First example: IDiscount](#4-first-example-idiscount)
5. [Constants in an interface](#5-constants-in-an-interface)
6. [extends vs implements](#6-extends-vs-implements)
7. [Problem when we add a new method (Java 7)](#7-problem-when-we-add-a-new-method-java-7)
8. [Java 8: default method](#8-java-8-default-method)
9. [Java 8: static method](#9-java-8-static-method)
10. [Java 9: private method](#10-java-9-private-method)
11. [Types of interface](#11-types-of-interface)
12. [Functional Interface (Java 8)](#12-functional-interface)
13. [Lambda Expression (Java 8)](#13-lambda-expression)
14. [Marker Interface (Java 1.0)](#14-marker-interface)
15. [Cloning](#15-cloning)
16. [Serialization and De-Serialization](#16-serialization-and-de-serialization)
17. [Cheat sheet](#17-cheat-sheet)
18. [Interview questions](#18-interview-questions)

---

## 1. Class recap

- **Class** = blueprint (plan) to create objects.
- A class has **data** (variables) and **methods** (functions). Data is used inside methods to do the business logic.

Example: Rapido (bike taxi app)

| Data | Meaning |
|------|---------|
| source, destination | input to the method |
| fare | result of the method (Rs.100, Rs.200 ...) |
| captain | rider |
| waitingTime | result of the method |

---

## 2. What is an Interface?

- An interface tells other classes **WHAT** needs to be done.
- **HOW** it is done is decided by the classes that implement it.
- An interface alone does nothing. It only tells other classes what to do.

```java
void calculateDiscount(int amount, int rate);      // WHAT  (no body)

void calculateDiscount(int amount, int rate) {
    // logic to calculate discount                 // HOW
}
```

**Abstract** = an idea / thought. A method without a body is abstract.

```
void calculateDiscount(int amount, int rate);   <-- WHAT (abstract)
{
    // implementation                           <-- HOW  (remove this body => abstract)
}
```

```
              +------------------+
              |    Interface     |   <-- the CONTRACT
              +------------------+
               ^        ^        ^
          implements implements implements
               |        |        |
           Class A   Class B   Class C     (all must implement every method)
```

---

## 3. Java 7 rules

1. An interface contains **only abstract methods** (no body).
2. By default every method is **public abstract** (even if you do not write it).
3. Other classes **implement** the interface and write the HOW part.
4. If a class implements an interface, it **signs a contract**: it must implement all the methods.
5. An interface cannot be private (a top-level interface is `public` or package-private). A *nested* interface can be private.
6. You **cannot create an object** of an interface (no constructor).

**Naming tip:** Companies write `I` before the interface name (`IDiscount`, `IAccount`, `IOrder`, `IPayment`). It is a habit, not a Java rule.

**Create in Eclipse:** `New > Project > src > New > Class (Driver)`, package `com.kodewala.interface1`. Then right click on the package: `New > Interface > IDiscount`.

---

## 4. First example: IDiscount

```java
package com.kodewala.interface1;

public interface IDiscount {
    // WHAT to do. By default: public abstract
    int calculateDiscount(int amount, int rate);
}
```

If a class implements it but does not write the method, we get this compile error:

```
The type FlightBooking must implement the inherited abstract method IDiscount.calculateDiscount(int, int)
```

```java
public class FlightBooking implements IDiscount {

    @Override
    public int calculateDiscount(int amount, int rate) {
        int finalFare = amount - (amount * rate) / 100;
        return finalFare;
    }
}
```

```java
public class BusBooking implements IDiscount {

    @Override
    public int calculateDiscount(int amount, int rate) {
        return amount;           // bus gives no discount
    }
}
```

Driver class – an **interface reference can hold a child object**:

```java
public class Driver {
    public static void main(String[] args) {
        IDiscount discount = new FlightBooking();
        int result = discount.calculateDiscount(200, 10);
        System.out.println(result);        // 180
    }
}
```

`IDiscount discount = new IDiscount();` -> **compile error** (cannot instantiate an interface).

### Why do we use an interface?

1. **Uniform implementation** – every class uses the same method name, parameters and return type.
2. **Control** – the interface decides what must be implemented.
3. If tomorrow something new comes, we change the interface and all implementing classes are forced to follow.

Banking example: without an interface one developer writes `sendMoney()`, another `transferMoney()`, another `fundTransfer()`. With `interface ITransfer { void transferMoney(); }` everybody uses the same name.

---

## 5. Constants in an interface

```java
public static final int MAX_VALUE = 100;     // constants are written in CAPITAL letters
```

- Every variable in an interface is **public static final** by default.
- You cannot have a normal instance variable. `int max_value = 100;` is also a constant automatically.

---

## 6. extends vs implements

```
class      <--extends---   class
Interface  <--implements-- class
Interface  <--extends----  Interface
```

```java
public class FlightBooking extends Object implements IDiscount { }
```

- A class extends **only one** class.
- A class can implement **many** interfaces: `class A implements I1, I2 { }`
- An interface can extend **many** interfaces: `interface I3 extends I1, I2 { }`

---

## 7. Problem when we add a new method (Java 7)

```
                    IBooking  (5 methods in 2010 + 1 new method in 2026)
                   /        |         \
         BusBooking   TrainBooking   FlightBooking
   (does not need it)
```

If we add one new method to the interface, **all** implementing classes must implement it – even a class that does not need it (like BusBooking). Old classes stop compiling.

Example interface (2010):

```java
package com.kodewala.interface2;

public interface IBooking {
    public abstract void book();
    public abstract void cancelBooking();
    public abstract Booking checkStatus();
    public abstract void search();
}
```

```java
public class BusBooking implements IBooking {

    @Override
    public void book() { System.out.println("BusBooking.book()"); }

    @Override
    public void cancelBooking() { System.out.println("BusBooking.cancelBooking()"); }

    @Override
    public Booking checkStatus() {
        Booking booking = new Booking();
        booking.setBookingId("MMTBB001");
        booking.setStatus("CONFIRMED");
        return booking;
    }

    @Override
    public void search() { System.out.println("BusBooking.search()"); }
}
```

```java
public class Booking {
    private String bookingId;
    private String status;

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
```

**Advantage:** the developer already knows *what* to do. He only thinks about *how* (the logic).

---

## 8. Java 8: default method

- `default` is **not an access modifier**, it is a **keyword**.
- A default method has a **body**, so it is **not abstract**.
- It is **optional**: classes can use it or override it. They are not forced.

```java
public interface IBooking {
    // 2010
    public abstract void book();
    public abstract void cancelBooking();
    public abstract Booking checkStatus();
    public abstract void search();

    // 2026 - new feature (auto upgrade) needed only by Rail
    public default void autoUpgrade() {
        System.out.println("IBooking.autoUpgrade()");
    }
}
```

```java
public class RailBooking implements IBooking {
    // abstract methods must be implemented ...

    @Override
    public void autoUpgrade() {                 // optional: only Rail overrides
        System.out.println("RailBooking.autoUpgrade() - upgrading seat");
    }
}
```

BusBooking and FlightBooking do not need to change.

**Backward compatibility** = when we add new functionality, the old functionality should not break.

**Purpose of default method:** in real projects 1 interface is implemented by 20 or 30 classes. If a new functionality is needed by only some of them, use a default method.

**Interview scenario:** "My interface changed. I don't want to disturb existing classes and I want to give the functionality to only some classes. How?" -> Use a Java 8 **default method**.

Java 8 interface can have: **abstract + default (+ static)** methods.

---

## 9. Java 8: static method

**Why?** To avoid **code duplication** for common/utility code.

Example: `printTicket()` is needed by Bus, Rail and Flight. Instead of writing 500 lines in each class, write it **once** in the interface.

```java
public interface IBooking {
    public static void printTicket(String path, String contents) {
        // 200 lines of code -> printing the ticket
        System.out.println("printing ticket... static method...");
    }
}
```

```java
// inside BusBooking / RailBooking / FlightBooking
void printTicket(String path, String contents) {
    IBooking.printTicket("", "");        // call with the INTERFACE NAME
}
```

- A static method of an interface is called with the **interface name**.
- It is **not inherited** by the implementing classes and cannot be overridden.

---

## 10. Java 9: private method

**Problem in Java 8:** several default methods repeat the same code (for example 25 lines to connect to the database).

```java
public default void autoUpgrade()      { /* 25 lines connect to DB + logic */ }
public default void sendNotification() { /* 25 lines connect to DB + logic */ }   // duplicate!
```

**Solution (Java 9):** write the common code once in a **private method**.

```java
public interface IBooking {

    public default void autoUpgrade() {
        connectToDB();
        System.out.println("IBooking.autoUpgrade() ...");
    }

    public default void sendNotification() {
        connectToDB();
        System.out.println("IBooking.sendNotification() ...");
    }

    private void connectToDB() {                      // Java 9 and above
        System.out.println("IBooking.connectToDB()");
    }
}
```

### Timeline

| Java version | New in interface | Reason |
|--------------|------------------|--------|
| 7 | abstract methods, constants | 100% contract |
| 8 | default method, static method | add features without breaking old classes, common utility code |
| 9 | private method | remove duplicate code in default methods |

---

## 11. Types of interface

| Type | Meaning |
|------|---------|
| Normal interface | more than one abstract method |
| Functional interface | exactly **one** abstract method (SAM), can have many default/static methods |
| Marker interface | **empty** interface, e.g. `Serializable`, `Cloneable` |
| Nested interface | interface inside an interface (or class), rarely used |

---

## 12. Functional Interface

- A Java 8 feature.
- **Why?** To support **Lambda expressions**. Lambda says: "I am only interested in the HOW part", so we can write the method **without its name**.

Example: in a training hall there is only a water bottle. I can say "I need that" without saying the name – still, it means the water bottle. In a functional interface there is only one method, so the name is not needed.

### @FunctionalInterface

It forces the interface to have **only one abstract method**.

```java
@FunctionalInterface
public interface IAccount {          // ERROR: no abstract method
}
// Invalid '@FunctionalInterface' annotation; IAccount is not a functional interface.
```

```java
@FunctionalInterface
public interface IAccount {          // ERROR: 2 abstract methods
    void openAccount();
    void closeAccount();
}
```

```java
@FunctionalInterface
public interface IAccount {          // CORRECT
    void openAccount();
}
```

- The annotation is **optional**. It only **checks the rule**. Without it, an interface with one abstract method is still functional.
- A functional interface may also have: **static**, **default** and **private** (Java 9+) methods.

```java
public interface IAccountMgmt {
    void accountDetails();           // functional interface
}

public interface IAccount {
    void openAccount();
    default void addBeneficiary() { }     // also functional
}
```

**Interview question:** What if the functional interface extends another interface that has an abstract method?

```java
@FunctionalInterface
public interface IAccount extends IAccountMgmt {   // ERROR
    void openAccount();
    default void addBeneficiary() { }
}
```

Now there are **2 abstract methods** (`openAccount()` and `accountDetails()`), so it is **not** a functional interface. If you remove the annotation, there is no error, but it is only a normal interface.

---

## 13. Lambda Expression

**Purpose:** to implement a method **without a name**. Only the **HOW** part is written (functional programming, Java 8).

```java
@FunctionalInterface
public interface IAccount {
    void openAccount();
}
```

```java
public class Driver {
    public static void main(String[] args) {

        IAccount account = () -> {
            System.out.println("Opening Account...");
        };                                  // ; is needed (end of statement)

        account.openAccount();
    }
}
```

Output:

```
Opening Account...
```

- `()` = parameters
- `->` = lambda sign (arrow)
- `{ }` = body (the HOW part)

If we change the interface, the lambda must change too:

```java
@FunctionalInterface
public interface IAccount {
    String openAccount(String name, String address, int balance);
}
```

```java
IAccount account = (name, address, amount) -> {
    System.out.println("Opening Account");
    return "account opened";
};

String result = account.openAccount("Kodewala", "BTM 2nd Stage", 10000);
System.out.println(result);
```

Output:

```
Opening Account
account opened
```

---

## 14. Marker Interface

- An interface **without any method**. Also called **Tag interface**.
- Examples: `Serializable`, `Cloneable`.

```java
public interface MyMarker {
}
```

**Purpose:** it helps to perform **special (critical) activities** that need **permission**, like cloning and serialization.

Real life: nobody can take a photocopy of your PAN card without your permission. In Java, the class must give permission before its object is cloned or serialized.

```
class Account implements Cloneable   --tag-->   JVM checks   -->   clone() allowed
```

**What is the state of an object?** The values of all its variables (attributes). Writing them to a file, network or database = serialization.

### Without permission

```java
public class Account {                  // does NOT implement Cloneable
    String name;
    String address;
    String accNo;

    public Account(String name, String address, String accNo) {
        super();
        this.name = name;
        this.address = address;
        this.accNo = accNo;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
```

```java
Account acc = new Account("Kodewala", "BTM 2nd Stage", "12345678");
Account acc1 = (Account) acc.clone();    // Exception: java.lang.CloneNotSupportedException
```

### With permission

```java
public class Account implements Cloneable {      // permission given
    ...
}
```

### How does the JVM know? -> `instanceof`

```java
if (acc instanceof Cloneable) {       // true, Account implements Cloneable
}
```

1. `acc` = reference variable of an object
2. `instanceof` = checks whether the object is an instance of a class or interface
3. `Cloneable` = marker interface

If the class (for example `Student`) does not implement the marker interface, `std instanceof Cloneable` is **false**.

> The marker interface has no methods because its only job is to give permission.

---

## 15. Cloning

**Cloning = copying an object.**

### Advantage

To avoid calling the constructor again and again.

```java
// Way 1: constructor runs 3 times
Account acc1 = new Account("Kodewala Academy", "123456789");
Account acc2 = new Account("Kodewala Academy", "123456789");
Account acc3 = new Account("Kodewala Academy", "123456789");

// Way 2: clone
Account clonedObjectOfAcc = (Account) acc.clone();
System.out.println(clonedObjectOfAcc.accNo);        // 123456789
```

`clone()` **creates a new object** in heap with the same field values. The constructor is **not** called.

### Why is clone() protected in the Object class?

- Cloning is a dangerous activity, it should not be exposed directly.
- Reason: **encapsulation and controlled access**. Java does not want every object to be cloned unless the class allows it.

```java
class Account {
    int accountNumber = 101;
}

Account a1 = new Account();
Account a2 = (Account) a1.clone();       // compile time error (clone() is protected)
```

**Solution:** implement `Cloneable`, override `clone()` and make it `public`.

```java
class Account implements Cloneable {
    int accountNumber = 101;

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
```

```java
public class Driver {
    public static void main(String[] args) throws CloneNotSupportedException {
        Account a1 = new Account();
        Account a2 = (Account) a1.clone();
        System.out.println(a2.accountNumber);        // 101
    }
}
```

| Question | Answer |
|----------|--------|
| Why `throws CloneNotSupportedException`? | `Object.clone()` declares this checked exception. It is thrown when the class does not implement `Cloneable`. |
| Why return type `Object`? | The original `clone()` returns `Object`. We can use a covariant return type (`Account`) when overriding. |
| What does `super.clone()` do? | `super` = parent class (Object). It creates a **new object with the same field values** and returns it. |

### Shallow cloning (default) – one level copy

`Object.clone()` is a **shallow copy**. Primitive fields are copied by value, but reference fields are copied as **references**, so the nested object is shared.

```java
public class Employee implements Cloneable {
    String empName;
    String empCode;
    Address address;          // object inside object (nested)

    public Employee(String empName, String empCode, Address address) {
        super();
        this.empName = empName;
        this.empCode = empCode;
        this.address = address;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
```

```java
public class Address {
    String line1;
    String line2;
    String city;

    public Address(String line1, String line2, String city) {
        super();
        this.line1 = line1;
        this.line2 = line2;
        this.city = city;
    }
}
```

```java
Address address = new Address("16th", "27th", "Bangalore");
Employee emp1 = new Employee("Chandan", "E101", address);

Employee clonedEmp = (Employee) emp1.clone();       // shallow clone
emp1.address.city = "Hyderabad";

System.out.println(emp1.address.city);              // Hyderabad
System.out.println(clonedEmp.address.city);         // Hyderabad  (shared Address!)
```

```
Heap (shallow)
 emp1       -----\
                  >---->  Address (16th, 27th, Hyderabad)   <-- common to both
 clonedEmp  -----/
```

### Deep cloning – clone the nested object also

```java
public class Address implements Cloneable {
    String line1; String line2; String city;
    // constructor as before

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
```

```java
public class Employee implements Cloneable {
    // fields and constructor as before

    @Override
    public Object clone() throws CloneNotSupportedException {
        Employee e = (Employee) super.clone();
        e.address = (Address) address.clone();       // clone nested object
        return e;
    }
}
```

```
Output (deep clone):
Hyderabad
Bangalore
```

```
Heap (deep)
 emp1       ---->  Address 1 (Hyderabad)
 clonedEmp  ---->  Address 2 (Bangalore)       <-- own copy
```

---

## 16. Serialization and De-Serialization

- **Serialization** = converting an **object into a byte stream** so we can save it in a file, store it in a database or send it over a network.
- **De-Serialization** = the reverse: bytes -> object.
- The serialized data is binary (machine code). It is **not readable** by humans.

```
Java object  --serialize-->  byte stream (1010101...)  --deserialize-->  Java object
                                   |
              file (.ser) / database / cloud (AWS S3, Azure) / network
```

File names like `account.ser`, `account.txt`, `account.data`, `account.bin` or `account` all work. Java does not force an extension.

### Marker interface

```java
public interface Serializable {      // java.io
}
```

Only objects of classes that **implement Serializable** can be serialized. Otherwise: `NotSerializableException`.

### Streams

| Class | Use |
|-------|-----|
| `FileOutputStream` | save into a file |
| `ByteArrayOutputStream` | save into memory as bytes |
| `socket.getOutputStream()` | send bytes over a network connection |
| `ObjectOutputStream` | writes an object (`writeObject`) |
| `ObjectInputStream` | reads an object (`readObject`) |

### Message class (WhatsApp style example)

```java
package com.whatsapp.message;

import java.io.Serializable;

public class Message implements Serializable {

    private static final long serialVersionUID = 1L;    // checked during de-serialization

    private String messageId;
    private String message;
    private transient String userId;                    // sensitive: skipped during serialization

    public Message(String messageId, String message, String userId) {
        super();
        this.messageId = messageId;
        this.message = message;
        this.userId = userId;
    }

    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
```

### Serialize

```java
package com.whatsapp.message;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MessageSerialization {

    public void serializeMsg(Message message) throws IOException {

        FileOutputStream fos = new FileOutputStream("message.ser");   // file is created on local machine
        ObjectOutputStream oos = new ObjectOutputStream(fos);         // object -> bytes -> fos

        oos.writeObject(message);                                     // write the object

        oos.close();
    }
}
```

```java
public class Driver {
    public static void main(String[] args) throws IOException {
        Message message = new Message("MSG1", "Hey there", "U123");

        MessageSerialization messageSerialization = new MessageSerialization();
        messageSerialization.serializeMsg(message);
    }
}
```

### De-Serialize

The reading side must have the **same class** (same package + class name) and the **same `serialVersionUID`**. Otherwise: `InvalidClassException`.

```java
package com.whatsapp.message;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Driver {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        FileInputStream fis = new FileInputStream("G:\\Workspace\\Serialization\\message.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Message message = (Message) ois.readObject();

        System.out.println("De-Serialized message: " + message.getMessage()
                           + " and userId is: " + message.getUserId());

        ois.close();
    }
}
```

Output:

```
De-Serialized message: Hey there and userId is: null
```

`userId` is `null` because it is `transient` – it was not saved.

| Keyword | Meaning |
|---------|---------|
| `Serializable` | marker interface = permission to serialize |
| `serialVersionUID` | class version number, must match on both sides |
| `transient` | field is skipped (default value after de-serialization) |

---

## 17. Cheat sheet

| Point | Rule |
|-------|------|
| Object of interface | not allowed (use child object with interface reference) |
| Methods (default) | `public abstract` |
| Variables | `public static final` (constants only) |
| class -> class | `extends` (one only) |
| class -> interface | `implements` (many) |
| interface -> interface | `extends` (many) |
| Java 8 | `default` and `static` methods |
| Java 9 | `private` methods |
| Functional interface | exactly 1 abstract method, used with lambda |
| Marker interface | empty, gives permission (`Serializable`, `Cloneable`) |
| `clone()` | shallow copy by default; deep copy = clone nested objects too |
| `transient` | skip field in serialization |

---

## 18. Interview questions

**Q1. What is an interface?**
A contract. It tells *what* to do; implementing classes decide *how*.

**Q2. Why do we use an interface?**
Uniform implementation, control (contract), loose coupling, multiple implementation.

**Q3. Can we create an object of an interface?**
No. No constructor and no real implementation. An interface reference can hold a child object.

**Q4. Default modifiers in an interface?**
Methods: `public abstract`. Variables: `public static final`.

**Q5. Interface vs abstract class?**

| Interface | Abstract class |
|-----------|----------------|
| abstract, default, static, private methods | abstract and normal methods |
| only constants | any variables |
| no constructor | has constructor |
| class can implement many | class can extend only one |

**Q6. What is a default method? Why was it introduced?**
A method with a body in an interface (keyword `default`). It was introduced for backward compatibility: add new methods without breaking old classes.

**Q7. Is `default` an access modifier?**
No, it is a keyword.

**Q8. Two interfaces have the same default method. A class implements both. What happens?**
Compile error until the class overrides the method. Use `A.super.show();` to choose one.

```java
interface A { default void show() { System.out.println("A"); } }
interface B { default void show() { System.out.println("B"); } }

class C implements A, B {
    @Override
    public void show() { A.super.show(); }       // prints A
}
```

**Q9. Why static method in an interface?**
To keep common/utility code in one place and avoid duplication. Call it with the interface name.

**Q10. Why private method in an interface?**
To remove duplicate code between default methods (Java 9).

**Q11. What is a functional interface? Is `@FunctionalInterface` compulsory?**
One abstract method (SAM). The annotation is optional; it only checks the rule.

**Q12. Examples of built-in functional interfaces?**
`Runnable`, `Callable`, `Comparator`, `Predicate`, `Function`, `Consumer`, `Supplier`.

**Q13. What is a lambda expression?**
A method without a name: `(parameters) -> { body }`. It gives only the HOW part.

**Q14. What is a marker interface? Examples?**
An empty interface that gives permission for special activities. `Serializable`, `Cloneable`.

**Q15. How does the JVM check the marker?**
Using `instanceof`.

**Q16. Why is `clone()` protected?**
Cloning is dangerous, so Java wants controlled access. The class must allow it (implement `Cloneable` and override `clone()` as public).

**Q17. Does `clone()` call the constructor?**
No. It creates a new object with the same field values.

**Q18. Shallow copy vs deep copy?**
Shallow: nested objects are shared (references copied). Deep: nested objects are cloned too.

**Q19. What is serialization?**
Converting an object to a byte stream (to store or send). De-serialization is the reverse.

**Q20. What is `serialVersionUID`?**
Version number of the class. It must match during de-serialization, else `InvalidClassException`.

**Q21. What is `transient`?**
The field is skipped in serialization. After de-serialization it has the default value (`null`, `0`, `false`).

**Q22. Are static fields serialized?**
No. They belong to the class, not the object.

**Q23. What if the class does not implement `Serializable`?**
`NotSerializableException`.

**Q24. What happens if the class does not implement `Cloneable` and we call `super.clone()`?**
`CloneNotSupportedException`.

---

Happy learning! Type every code example yourself in Eclipse and run it.
