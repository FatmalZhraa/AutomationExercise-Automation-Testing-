# Automation Exercise - Test Automation Project

## Project Overview

This project is an automated testing framework developed for the **Automation Exercise** website using **Selenium WebDriver**, **Java**, and **TestNG**. The framework follows the **Page Object Model (POM)** design pattern to ensure maintainability, reusability, and scalability.

The main objective of this project is to automate the testing of core functionalities of the Automation Exercise website, including user registration, login, contact forms, product search, cart operations, and checkout processes.

---

## Website Under Test

**URL:** https://automationexercise.com/

---

## Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven
* Page Object Model (POM)
* Extent Reports
* WebDriverManager

---

## Project Structure

```
AutomationExercise/
│
├── src/test/java
│   ├── tests
│   ├── pages
│   ├── models
│   └── utilities
│
├── src/test/resources
│
├── test-output
│   └── ExtentReports
│
├── screenshots
│
├── pom.xml
└── Main_Suite.xml
```

---

## Implemented Test Scenarios

### User Management

* Register New User
* Login with Valid Credentials
* Login with Invalid Credentials
* Logout User
* Delete User Account

### Product Features

* Verify Products Page
* Search Product
* View Product Details
* Add Product to Cart
* Remove Product from Cart

### Contact Us

* Submit Contact Us Form
* Verify Success Message

### Cart & Checkout

* Add Products to Cart
* Verify Cart Details
* Proceed to Checkout
* Place Order

---

## Design Pattern

This project uses the **Page Object Model (POM)** design pattern where:

* Each web page is represented by a separate Java class.
* Web elements are stored using `@FindBy` annotations.
* Reusable actions are implemented in a base page class.
* Test scripts remain clean and maintainable.

---

## Test Execution

### Run All Tests

```bash
mvn clean test
```

### Run Using TestNG Suite

```bash
Main_Suite.xml
```

---

## Reporting

The framework generates:

* TestNG Reports
* Extent Reports
* Execution Logs

After execution, open:

```
test-output/ExtentReports/ExtentReport.html
```

to view the detailed test execution report.

---

## Features of the Framework

* Page Object Model (POM)
* Reusable methods
* Explicit waits
* Data-driven testing support
* Automatic reporting
* Easy maintenance and scalability

---

## Author

**Fatma Elzhraa Mahmoud**

Software Testing & Automation Engineer 

---

## Future Enhancements

* Add API testing using Rest Assured
* Implement Data Provider with Excel
