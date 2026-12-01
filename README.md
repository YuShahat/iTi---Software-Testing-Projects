# iTi - Software Testing Projects

A collection of software testing projects covering Manual Testing,
UI Automation, and API Automation.

## Projects

### 01 - Manual Testing
E-Commerce website testing project.
Requirements, test design and execution for the main shop flows: registration, login, products, search, cart, checkout and the contact form.

- 16 requirements, 31 scenarios and 95 test cases, all linked in a traceability matrix.
- Test cases, bug log and dashboard are in one Excel workbook, so the totals update when I enter a result.
- 16 test cases executed so far and 6 defects logged. The most serious one: an expired card is accepted at payment.

[View Project →](./01-Manual-Testing)

---

### 02 - Selenium Automation
UI tests for the customer journey, written in Java with Selenium, TestNG and Maven.

- Page Object Model with a shared base page for waits and clicks.
- Seven tests: login (valid, wrong password, logout), registration, add to cart, cart content and checkout.
- Failed tests are written to an Extent report together with a screenshot.
- One real problem I hit: an ad iframe covered the *Pay and Confirm Order* button and the click failed with `ElementClickInterceptedException`. The click helper now falls back to a JavaScript click.

[View Project →](./02-Selenium-Automation)

---

### 03 - API Automation
API tests for products, search, brands, login and account creation, written in Java with REST Assured and TestNG.

- Eight automated tests and twelve documented test cases.
- Each API area has its own client class, so the tests contain only the checks.
- Two things I found while testing: the login endpoint answers HTTP 200 even for wrong credentials (the real status is only inside the JSON), and the brands list contains duplicate names.
- Runs on every push with GitHub Actions. A Postman collection with the same requests is included.

[View Project →](./03-API-Automation)

## Tools

Java 21, Selenium, REST Assured, TestNG, Maven, ExtentReports, GitHub Actions, Postman, Excel, Git.