# Selenium Java Test Automation Framework

## About This Project
This is an end-to-end test automation framework built using Selenium WebDriver with Java.
It follows the Page Object Model (POM) design pattern to ensure maintainable and reusable code.

## Tech Stack
- Java 21
- Selenium WebDriver 4.x
- TestNG
- Maven
- WebDriverManager
- IntelliJ IDEA

## Framework Structure
src
└── test
└── java
├── pages
│   ├── LoginPage.java
│   ├── ProductsPage.java
│   ├── CartPage.java
│   └── CheckOutPage.java
└── tests
├── BaseTest.java
└── SauceDemoTest.java

## Test Scenarios Covered
- Successful login with valid credentials
- Add product to cart
- Complete end-to-end purchase flow

## Application Under Test
SauceDemo - https://www.saucedemo.com

## How To Run Tests

### Prerequisites
- Java JDK 21 installed
- Maven installed
- Chrome browser installed

### Steps
1. Clone the repository
   git clone https://github.com/SahanaNavalgatti/selenium-java-portfolio

2. Navigate to project folder
   cd selenium-java-portfolio

3. Run tests
   mvn test

## Design Patterns Used
- Page Object Model (POM)
- Base Test class for common setup and teardown

## Author
Sahana Navalgatti