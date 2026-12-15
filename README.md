# E-Commerce Website — Sprint-2 (Java, TestNG & Manual Testing)

![Java](https://img.shields.io/badge/Java-11-orange)
![Maven](https://img.shields.io/badge/Build-Apache%20Maven-blue)
![TestNG](https://img.shields.io/badge/Testing-TestNG%207.10.2-green)
![Tests](https://img.shields.io/badge/Tests%20Passing-19%2F19-brightgreen)

A structured **Sprint-2 Quality Assurance & Test Automation** project built using **Core Java**, **Apache Maven**, **TestNG**, and **Manual Testing Documentation**. The project validates core business workflows across five key e-commerce modules—**Registration**, **Login**, **Products**, **Payment**, and **Logout**—applying Object-Oriented Programming (OOP) principles alongside comprehensive manual test artifacts.

---

## Key Modules Covered

| Module | Automated Service & Tests | Functional Scope |
| :--- | :--- | :--- |
| **1. Registration** | `RegistrationService.java` / `RegistrationTest.java` | Mandatory field checks, email format validation, duplicate email detection (via loop), minimum password length, and password confirmation matching. |
| **2. Login** | `LoginService.java` / `LoginTest.java` | Iterative credential lookup using `ArrayList` and `for-each` loop, empty input rejection, unregistered email handling, wrong password checks, and session state tracking. |
| **3. Products** | `ProductService.java` / `ProductsTest.java` | Encapsulated catalog display, case-insensitive product search, unavailable product handling, and shopping cart item/total price calculation. |
| **4. Payment** | `PaymentService.java` / `PaymentTest.java` | Authenticated checkout enforcement, empty cart rejection, payment method validation, and successful payment confirmation. |
| **5. Logout** | `LogoutService.java` / `LogoutTest.java` | Active session termination, unauthenticated logout rejection, and post-logout protected route redirection. |

---

## OOPs Design & Architecture

* **Abstraction (`BaseService.java`):** Defines the abstract contract `getModuleName()` enforced across all module services and centralizes reusable defensive validation (`isNullOrEmpty(String)`).
* **Encapsulation (`User.java`, `Product.java`, & Service Classes):** Protects entity attributes and internal module state (`private` fields, lists, cart totals, and session flags) behind controlled constructors, getters/setters, and public service methods.
* **Inheritance & Modularity:** All five service classes extend `BaseService`, separating domain models (`com.ecommerce.models`), business logic (`com.ecommerce.services`), and test suites (`com.ecommerce.tests`).

---

## Project Folder Structure

```text
ecommerce-sprint2/
├── .gitignore
├── pom.xml
├── README.md
├── docs/
│   ├── Ecommerce_Sprint2_Manual_Testing_Documentation.xlsx
│   └── Ecommerce_Sprint2_Project_Documentation.pdf
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── ecommerce/
    │               ├── base/
    │               │   └── BaseService.java
    │               ├── models/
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
   git clone https://github.com/<your-username>/ecommerce-sprint2.git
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
* **[`Ecommerce_Sprint2_Manual_Testing_Documentation.xlsx`](docs/Ecommerce_Sprint2_Manual_Testing_Documentation.xlsx):** Includes the **Sprint-2 Test Plan**, **20 Manual Test Cases** (`TC_REG_01`–`TC_LGT_03`) with full automation traceability, and a **Defect/Bug Report** log.
* **[`Ecommerce_Sprint2_Project_Documentation.pdf`](docs/Ecommerce_Sprint2_Project_Documentation.pdf):** Complete 15-section technical report covering system architecture, OOPs design, module specifications, validation logic, and test execution summaries.
