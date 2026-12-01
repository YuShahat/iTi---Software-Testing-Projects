# E-Commerce Selenium Automation

UI test automation for the [Automation Exercise](https://automationexercise.com) practice shop, written in Java with Selenium WebDriver, TestNG and Maven. It follows the Page Object Model and covers the main customer journey: register, log in, browse products, add to cart and check out.

## Tech stack

- Java 21
- Selenium WebDriver 4.45
- TestNG 7.12
- Maven
- ExtentReports 5 (HTML report with screenshots on failure)
- Microsoft Edge by default; Chrome and Firefox are supported through a setting

## Project structure

```text
.
├── pom.xml
├── testng.xml
├── docs
│   └── Test_Documentation.xlsx        Test cases, bug log and summary
├── media
│   └── checkout-test.mp4              Recording of the checkout test
├── reports                            Generated Extent report and failure screenshots (git-ignored)
└── src
    ├── main/java
    │   ├── drivers/DriverFactory      Creates one browser per thread
    │   ├── models                     UserAccount and PaymentDetails test data
    │   ├── pages                      BasePage and the page objects
    │   └── utils                      ConfigReader, WaitUtils, ScreenshotUtil, ExtentReportManager
    └── test
        ├── java
        │   ├── base/BaseTest          Browser setup/teardown and the shared login step
        │   ├── listeners/TestListener Extent report entries and failure screenshots
        │   └── tests                  The test classes
        └── resources/config.properties
```

## How the framework is organised

- **Page Object Model.** Each page has its own class with its locators and actions; tests only call those actions and make the assertions.
- **BasePage.** Shared click, type, select and wait helpers, plus the header links (log out, delete account, open Products, open Cart) that exist on every page. Its `click` handles the ad iframes of the site (see Known issues).
- **Driver factory.** `DriverFactory` creates the browser from the `browser` setting and keeps it in a `ThreadLocal`, so tests do not share a driver.
- **Configuration layers.** `ConfigReader` reads a JVM property first, then an environment variable (`TEST_EMAIL`, `TEST_PASSWORD`, ...), then `config.properties`. Credentials can be changed without editing code.
- **Test data objects.** `UserAccount.random()` builds a new user with a unique email on every run; `PaymentDetails` holds the test card.
- **Reporting.** `TestListener` writes each test to `reports/ExtentReport.html` and attaches a screenshot when a test fails.

## Test coverage

| Test class | What it checks | Test cases in the Excel file |
|---|---|---|
| `LoginTest` | Valid login, wrong password error, logout | TC-004, TC-005, TC-006, TC-009 |
| `RegisterTest` | Register a new user, then delete the account | TC-001 |
| `ProductsTest` | Open Products, add the first product, confirmation message | TC-010, TC-013, TC-014 |
| `CartTest` | The added product appears in the cart | TC-016, TC-017 |
| `CheckoutTest` | Cart to payment to order confirmation | TC-021, TC-024, TC-027 |

The Excel file holds 30 designed test cases; 13 of them are automated and the rest are manual or planned.

## Running the tests

Requirements: JDK 21 or newer, Maven, and a browser (Edge by default).

```bash
# run the whole suite
mvn clean test

# use another browser, headless
mvn clean test -Dbrowser=chrome -Dheadless=true

# use a different account (it must already exist on the site)
mvn clean test -Demail=you@example.com -Dpassword=YourPassword
```

Selenium Manager downloads the matching browser driver automatically.

After a run, open `reports/ExtentReport.html`. Screenshots of failed tests are saved in `reports/screenshots`.

## Test documentation

`docs/Test_Documentation.xlsx` has three sheets:

- **Summary**: totals and a per-module table, calculated by formulas from the test case sheet.
- **Test_Cases**: 30 test cases with priority, type, the automated test that covers them, status and comments.
- **Bug_Log**: defects found. It is empty because no product defect has been confirmed so far.

The statuses come from the last recorded run on 2026-08-10 (Windows 10, Edge). The code was refactored after that run, so re-run the suite and update the Status column to keep the document current.

## Known issues and what I learned

- **Ad iframes block clicks.** In one run the checkout test failed with `ElementClickInterceptedException` because a Google ad iframe covered the *Pay and Confirm Order* button. `BasePage.click` now scrolls the element into view and falls back to a JavaScript click when this happens.
- **Shared data on a public site.** Registration uses a unique email each run and deletes the account at the end, so the test does not leave data behind.
- The login, products, cart and checkout tests need an existing account. The default one is in `config.properties`; replace it if it no longer exists.

## Next steps

- Automate the negative checkout cases (empty fields, invalid card).
- Add a registration-to-checkout end-to-end test (TC-029).
- Run the suite in GitHub Actions.
