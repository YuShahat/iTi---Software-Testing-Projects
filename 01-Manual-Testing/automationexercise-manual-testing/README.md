# Manual Testing - Automation Exercise E-Commerce Website

Manual QA project that covers the main customer journeys of [Automation Exercise](https://automationexercise.com), a public practice e-commerce site: requirements analysis, test planning, test case design, defect reporting and requirements traceability.

## Project status

- **Test design: complete** - 16 requirements, 31 scenarios, 95 test cases.
- **Test execution: in progress** - 16 of 95 test cases executed (13 passed, 3 failed). 6 defects logged (1 Critical, 2 High, 2 Medium, 1 Low).
- Results, bugs and the dashboard are kept in the tracker workbook and summarised in the [test summary report](docs/06_Test_Summary/Test_Summary_Report.md).

## What is covered

| Module | Test cases |
|---|---|
| Registration | 15 |
| Login & Logout | 14 |
| Products | 13 |
| Search | 11 |
| Cart | 14 |
| Checkout | 15 |
| Contact Us | 13 |
| **Total** | **95** |

Test design techniques used: positive and negative testing, equivalence partitioning, boundary value analysis (quantities, lengths, card number and CVC lengths) and error guessing (script tags, SQL-like strings, case and whitespace in emails).

## Repository structure

```text
.
├── README.md
├── docs
│   ├── 01_Requirements          Requirements and traceability table
│   ├── 02_User_Stories          User stories with acceptance criteria
│   ├── 03_Test_Plan             Scope, approach, environment, entry/exit criteria, risks
│   ├── 04_Test_Scenarios        Scenarios per module
│   ├── 05_Test_Execution
│   │   ├── Test_Execution_Tracker.xlsx   Test cases, Bug_Log, RTM and Dashboard
│   │   └── Test_Case_Index.md            Readable list of all test cases
│   ├── 06_Test_Summary          Test summary report
│   └── diagrams                 Process diagrams (user flow, login flow, checkout flow, bug life cycle, STLC)
├── evidence                     Screenshots of failed tests, named after the bug ID
└── screenshots                  Pages of the website under test
```

## How the tracker workbook works

`Test_Execution_Tracker.xlsx` has one sheet per module with all test cases, plus:

- **Bug_Log** - defects with severity, priority, steps, expected/actual result and evidence.
- **RTM** - each requirement with its user story, scenarios and test cases; the counts and result are formulas.
- **Dashboard** - totals, pass rate, results per module and priority, bug severity and charts. Everything is calculated from the module sheets and Bug_Log, so it updates automatically when you record results.

Open `docs/05_Test_Execution/Test_Case_Index.md` for a quick read without opening Excel.

## Test environment

Windows 10, Google Chrome (latest), stable internet connection. Test accounts use `example.com` addresses and a dummy card number.

## Documents

1. [Requirements](docs/01_Requirements/Requirements.md)
2. [User stories](docs/02_User_Stories/User_Stories.md)
3. [Test plan](docs/03_Test_Plan/Test_Plan.md)
4. [Test scenarios](docs/04_Test_Scenarios/Test_Scenarios.md)
5. [Test case index](docs/05_Test_Execution/Test_Case_Index.md)
6. [Test summary report](docs/06_Test_Summary/Test_Summary_Report.md)

## Website screenshots

| Page | File |
|---|---|
| Home | [01_home_page.png](screenshots/01_home_page.png) |
| Signup / Login | [02_login_page.png](screenshots/02_login_page.png) |
| Signup form | [03_signup_page.png](screenshots/03_signup_page.png) |
| Products | [04_products_page.png](screenshots/04_products_page.png) |
| Cart | [05_cart_page.png](screenshots/05_cart_page.png) |
| Checkout | [06_checkout_page.png](screenshots/06_checkout_page.png) |
| Site's own test case list | [07_site_test_cases_page.png](screenshots/07_site_test_cases_page.png) |

## Tools

Microsoft Excel, Markdown, Git and GitHub, Google Chrome with DevTools (viewport checks).

## Possible next steps

Automate the smoke suite with Selenium and Java, API testing with Postman, defect tracking in Jira.

## Author

Youssef Shahat
