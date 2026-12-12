# Java OOP Bank Account

A small console bank app built to practice the object-oriented topics from the Udemy course **[Core Java for Automation Testers - Coding made Easy](https://www.udemy.com/course/core-java-tutorials/)** by Rahul Shetty Academy.

It opens savings and checking accounts, makes deposits and withdrawals, applies interest, declines withdrawals that exceed the available funds and prints a statement.

## What's covered

| Course section | Where it's used |
| --- | --- |
| Interfaces and abstract classes | `Transactable` interface, abstract `Account` with abstract `getAccountType()` |
| Inheritance | `SavingsAccount` and `CheckingAccount` extend `Account` |
| Polymorphism (overriding and overloading) | `getAvailableFunds()` / `toString()` overridden; `deposit(amount)` and `deposit(amount, description)` overloaded |
| Date classes | `Transaction` stamps each entry with `java.util.Date` and `SimpleDateFormat` |
| Constructors | Overloaded constructors in `Account` and `CheckingAccount`, chained with `this(...)` |
| `super` and `this` keywords | `super(...)` in subclass constructors, `super.toString()`, `this.field = field` |
| Instance, class (static) and local variables | `balance` (instance), `nextAccountNumber` (static), loop/method variables (local) |
| Exceptions | Custom checked `InsufficientFundsException`, `IllegalArgumentException`, `try`/`catch`/`finally` in `Main` |
| `final` keyword | `BANK_NAME`, `MIN_BALANCE`, `final` fields like `accountNumber` |
| Encapsulation | Private fields exposed only through getters and controlled methods |

All files are in `src/main/java/com/samcosta/bank/`.

## How to run

Requires Java 17+ and Maven.

```bash
mvn compile exec:java
```

You can also open the project in your IDE and run `Main.java`.
