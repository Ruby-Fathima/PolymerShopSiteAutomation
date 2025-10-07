## Polymer Shop Automation Framework
---
A **Selenium Automation Framework** built using **Page Object Model (POM)** and **TestNG** for the **Polymer Shop E-commerce Website**.  
This project focuses on creating a clean, maintainable, and scalable automation structure with support for data-driven testing, configuration management, and multi-browser execution.

---

##  Project Overview
This framework automates core functionalities of the [Polymer Shop Demo Site](https://shop.polymer-project.org/) such as:

- Navigating between categories (Men, Women)
- Viewing product listings and details
- Adding/removing items from the cart
- Validating checkout flow and total calculations
- Running data-driven test cases with TestNG

---
## Framework Design

The project is structured using **Page Object Model**, separating UI elements and test logic for better reusability and maintenance.

```
PolymerShop-Automation/
│
├── src/
│   ├── main/java/
│   │   ├── com/polymershop/pages/
│   │   │   ├── BasePage.java
│   │   │   ├── HomePage.java
│   │   │   ├── ProductListingPage.java
│   │   │   ├── ProductDetailPage.java
│   │   │   ├── CartPage.java
│   │   │   └── CheckoutPage.java
│   │   ├── com/polymershop/utils/
│   │   │   ├── ExcelReader.java
│   │   │   └── ConfigReader.java
│   │   ├── com/polymershop/managers/
│   │   │   └── DriverManager.java
│   │   └── com/polymershop/enums/
│   │       └── Category.java
│   │
│   └── test/java/
│       ├── com/polymershop/tests/
│       │   ├── BaseTests.java
│       │   ├── HomePageTests.java
│       │   ├── ProductListingpageTests.java
│       │   ├── ProductDetailsPageTests.java
│       │   ├── CartPageTests.java
│       │   └── CheckoutPageTests.java
│       ├── com/polymershop/listeners/
│       │   └── TestListener.java
│       └── com/polymershop/suites/
│       │    └── TestNGRunner.java
│       └──com/polymershop/data/
│           └── TestDataProvider.java
│
├── resources/
│   ├── config.properties
│   ├── testdata.xlsx
│   └── testng.xml
│
└── reports/
│   ├── PolymerShopReport.html/
│   ├── screenshots /
│          ├──Failed
│          ├──Skipped       
└── test-output 
       ├── index.html/
       └── logs/


```

## Core Components

```
| Module    | Description                                                |
|-----------|------------------------------------------------------------|
| Pages     | Contains all POM classes (HomePage CartPage, CheckoutPage) |
| Utils     | Common utilities (ExcelReader, ConfigReader, Logger setup) |
| Managers  | WebDriver and configuration management                     |
| Data      | Test data providers for data-driven tests                  |
| Test      | TestNG test classes covering different features            |
| Listeners | Custom TestNG listeners for reporting and screenshots      |
```
---

## Features
✅ **Page Object Model (POM)** — clean separation of test logic and UI actions  
✅ **TestNG Integration** — parallel execution, grouping, and reporting  
✅ **Data-Driven Testing** — Excel-based test inputs  
✅ **Cross-Browser Testing** — Chrome and Firefox support  
✅ **Configuration Management** — centralized property file handling  
✅ **Failure Screenshots** — automatic capture on test failure  
✅ **HTML Reports** — generated after each test execution using Extent reports 

---

##  Configuration
**config.properties**:

```properties
browser=firefox
url=https://shop.polymer-project.org
implicit.wait=10
explicit.wait=20
screenshot.path=output/screenshots/
```

You can easily modify the browser or wait settings here before test execution.

---

#Test Coverage (25+ Cases)

```
| Module          | Sample Test Scenarios                                               |
|-----------------|---------------------------------------------------------------------|
| Home Page       | Verify homepage load, menu links, and product sections              |
| Product Listing | Check product grid, product Images, product Price and pagination    |
| Product Details | Validate product info, image gallery, add to cart                   |
| Shopping Cart   | Add/remove items, update quantity, check total                      |
| Checkout        | Test form validation, payment, and order confirmation               |

```
## Test Execution
1. Run Test

```bash
mvn test
```
2. Run tests using **TestNG XML configuration**:

```bash
mvn clean test -DsuiteXmlFile=testng.xml
```
You can also run specific test suites (Chrome, Firefox) or parameterize browsers directly.

---
## Reporting
**Reporting & Output**

- **Extent Reports (HTML)**: Detailed and visually rich HTML report with test status, screenshots, logs, and execution timeline.
Generated under: `reports/PolymerShopReport.html`

- **TestNG HTML Reports**: Basic test summary generated automatically under test-output/index.html.

- **Screenshots**: Captured in `/report/screenshots/` for **failed** and **skipped** tests.

- **Logs**: Execution details stored in /output/logs/.

#Browser Support
-Firefox (default)
-Chrome
-Edge

##  Tech Stack

```
-------------------------------------------------------
| Tool               |          Purpose               |
|--------------------|--------------------------------|
| Java               | Core programming language      |
| Selenium WebDriver | Browser automation             |
| TestNG             | Test management & reporting    |
| Apache POI         | Excel data handling            |
| Maven              | Build & dependency management  |
| TestNG HTML Reports| Test reporting                 |
-------------------------------------------------------
```
## Future Enhancements

- Integrate Allure for advanced reporting  
- Add Jenkins CI/CD pipeline  
- Extend browser coverage (Safari)  
- Include API integration testing layer  

---
## Author
**Ruby Fathima**  
_ Passionate about clean frameworks and practical design._  
🔗 [Polymer Shop Demo Site](https://shop.polymer-project.org/)
