# E-Commerce Website — Sprint-2 (Java, OOPs, TestNG & Manual Testing)

![Java](https://shields.io)
![Maven](https://shields.io)
![TestNG](https://shields.io)
![Tests](https://shields.io)

A structured **Sprint-2 Quality Assurance & Test Automation** project built using **Core Java**, **Apache Maven**, **TestNG**, and **Manual Testing Documentation**. The project validates core business workflows across five key e-commerce modules—**Registration**, **Login**, **Products**, **Payment**, and **Logout**—applying Object-Oriented Programming (OOP) principles alongside comprehensive manual test cases and bug reporting.

---

## Key Modules Covered

| Module | Service & Test Classes | Functional Scope |
| :--- | :--- | :--- |
| **1. Registration** | `RegistrationService.java` / `RegistrationTest.java` | Mandatory field validation, email format checks, duplicate email detection (via `for-each` loop), minimum password length, and password confirmation matching using `User` POJO. |
| **2. Login** | `LoginService.java` / `LoginTest.java` | Iterative credential lookup using `ArrayList<User>` and a `for-each` loop, blank input rejection, unregistered email handling, wrong password checks, and session state tracking. |
| **3. Products** | `ProductService.java` / `ProductsTest.java` | Encapsulated `Product` catalog display, case-insensitive product search, unavailable product validation, and shopping cart item/total price calculation. |
| **4. Payment** | `PaymentService.java` / `PaymentTest.java` | Encapsulated `Payment` POJO validation enforcing authenticated checkout, non-empty cart verification, valid payment method check, and transaction approval. |
| **5. Logout** | `LogoutService.java` / `LogoutTest.java` | Active session termination, unauthenticated logout rejection, and post-logout protected page redirection. |

---

## OOPs Design & Architecture

* **Abstraction (`BaseService.java`):** Defines the abstract contract `getModuleName()` enforced across all five service classes and centralizes reusable defensive validation (`isNullOrEmpty(String)`).
* **Encapsulation (`User.java`, `Product.java`, `Payment.java` & Service Classes):** Protects entity attributes and internal module state (`private` fields, collections, cart totals, and session flags) behind controlled constructors, getters/setters, and public service methods.
* **Inheritance & Modularity:** All five service classes extend `BaseService`, cleanly separating domain models (`com.ecommerce.models`), business logic (`com.ecommerce.services`), and automated test suites (`com.ecommerce.tests`).

---

## Project Folder Structure

```text
ecommerce-sprint2/
├── .gitignore
├── pom.xml
├── README.md
├── docs/
│   ├── Ecommerce_Sprint2_Manual_Testing_Documentation.xlsx
│   └── Ecommerce_Sprint2_Project_Documentation.docx
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── ecommerce/
    │               ├── base/
    │               │   └── BaseService.java
    │               ├── models/
    │               │   ├── Payment.java
    │               │   ├── Product.java
    │               │   └── User.java
    │               └── services/
    │                   ├── LoginService.java
    │                   ├── LogoutService.java
    │                   ├── PaymentService.java
    │                   ├── ProductService.java
    │                   └── RegistrationService.java
    └── test/
        └── java/
            └── com/
                └── ecommerce/
                    └── tests/
                        ├── LoginTest.java
                        ├── LogoutTest.java
                        ├── PaymentTest.java
                        ├── ProductsTest.java
                        └── RegistrationTest.java
```

---

## Prerequisites & Execution

### Prerequisites
* **Java Development Kit (JDK):** Version 11 or higher
* **Apache Maven:** 3.6+ (or Eclipse / IntelliJ IDEA with built-in Maven & TestNG support)

### How to Run the Automated Test Suite
1. Clone this repository:
   ```bash
   git clone https://github.com<your-username>/ecommerce-sprint2.git
   cd ecommerce-sprint2
   ```
2. Run all TestNG tests using Maven:
   ```bash
   mvn test
   ```
   *(Alternatively, in **Eclipse IDE**, right-click the project or `com.ecommerce.tests` package and select **Run As > Maven test** or **Run As > TestNG Test**.)*

---

## Test Execution Results (`19/19 Passing`)

Running `mvn test` executes all **19 prioritized `@Test` methods** across the five test classes with zero failures:

```text
Empty Login Validation Passed
Invalid Login Passed
Unregistered Email Validation Passed
Valid Login Passed
Login Status Verified
Logout Without Login Rejected
Logout Successful
Logout Status Verified
Payment Without Login Rejected
Payment Without Product Rejected
Payment Successful
Products Displayed Successfully
Product Search Passed
Product Selected Successfully
Unavailable Product Validation Passed
Empty Registration Validation Passed
Existing Email Validation Passed
Invalid Email Validation Passed
Password Mismatch Validation Passed
Registration Successful

Tests run: 19, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## Manual Testing & Project Documentation

All QA documentation deliverables are stored inside the [`docs/`](docs/) directory:
* **[`Ecommerce_Sprint2_Manual_Testing_Documentation.xlsx`](docs/Ecommerce_Sprint2_Manual_Testing_Documentation.xlsx):** Contains the **Sprint-2 Test Plan**, **Manual Test Cases**, and **Bug Report** tracking log.
* **[`Ecommerce_Sprint2_Project_Documentation.docx`](docs/Ecommerce_Sprint2_Project_Documentation.docx):** Complete 15-section project report covering system architecture, OOPs design, module specifications, validation logic, automated TestNG results, and manual testing/bug report summaries.
