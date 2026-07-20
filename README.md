# Spring Banking System with Factory Design Pattern

A Spring Framework application demonstrating the **Factory Design Pattern** and **Dependency Injection (DI)** to handle banking operations dynamically across multiple bank providers (e.g., SBI, HDFC).

---

## 📌 Features

- **Factory Design Pattern**: Dynamically instantiates specific bank beans (`SBI`, `HDFC`) using `BankFactory` and `ConcreteBankFactory`.
- **Spring Framework Integration**: Annotations `@Component`, `@Autowired`, and `@Configuration` manage object creation and dependency injection.
- **Banking Operations**: Support for core banking operations:
  - Account deposit
  - Account withdrawal
  - Display customer and account details
- **Java-Based Configuration**: Uses `AnnotationConfigApplicationContext` without XML configurations.

---

## 🛠️ Architecture & Design

```
src/main/java/com/nit/
├── beans/
│   ├── Bank.java                 (Interface defining banking operations)
│   ├── SBI.java                  (Concrete implementation of Bank for SBI)
│   ├── HDFC.java                 (Concrete implementation of Bank for HDFC)
│   ├── BankFactory.java          (Factory Interface)
│   ├── ConcreteBankFactory.java  (Concrete Factory returning Bank instance)
│   └── Customer.java              (Spring Component representing customer)
├── config/
│   └── AppConfig.java            (Spring Java Configuration with ComponentScan)
└── test/
    └── Main.java                 (Main Execution Class)
```

---

## 📋 Prerequisites

- **Java Development Kit (JDK)** 17 or higher
- **Apache Maven** 3.8+

---

## 🚀 Getting Started

### 1. Clone the repository
```bash
git clone <YOUR_REPOSITORY_URL>
cd Spring-Proj-02-BankingSystemwithFactoryDesignPattern
```

### 2. Build the project
```bash
mvn clean compile
```

### 3. Run the application
```bash
mvn exec:java -Dexec.mainClass="com.nit.test.Main"
```

---

## 💻 Sample Output

```text
Deposit successful. Current Balance: 10000.0
Withdraw successful. Current Balance: 5000.0
Customer ID: 1234
Customer Name: Kshitija
Bank: HDFC, Current Balance: 5000.0
```

---

## 📜 License

This project is open-source and available under the [MIT License](LICENSE).
