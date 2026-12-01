# Test Plan

| | |
|---|---|
| **Project** | Manual testing of the Automation Exercise e-commerce website |
| **Application URL** | https://automationexercise.com |
| **Prepared by** | Youssef Shahat |
| **Version** | 1.0 |
| **Test type** | Manual, black-box, functional |

## 1. Introduction

This plan describes how the main customer journeys of the Automation Exercise website are tested: registration, login and logout, browsing and searching products, managing the cart, checkout and contacting support. The site is a public practice application, so the goal is also to practise a complete test process: analysing requirements, designing test cases, executing them, reporting defects and tracing everything back to the requirements.

## 2. Objectives

- Check that each requirement in `docs/01_Requirements/Requirements.md` behaves as described.
- Find functional defects in the core purchase flow (register, log in, add to cart, check out).
- Check that invalid input is handled with a clear message and does not break the page.
- Keep every test case traceable to a requirement.

## 3. Scope

**In scope:** Registration and account deletion, Login and Logout, Products (list, details, category and brand filters, reviews), Search, Cart, Checkout and payment form validation, Contact Us.

**Out of scope:** real payment processing, API testing, performance and load testing, security testing beyond basic input checks (script tags and SQL-like strings), subscription box, video tutorials.

## 4. Test approach

| Item | Approach |
|---|---|
| Test design techniques | Equivalence partitioning, boundary value analysis, error guessing, positive and negative testing |
| Test levels | System testing through the user interface |
| Test types | Functional, UI checks, basic input-security checks, smoke (priority Critical/High tests) |
| Test cases | 95 test cases in 31 scenarios, prepared before execution and stored in the tracker workbook |
| Execution | Each case is run manually; the actual result, status and date are recorded in the tracker |
| Defects | Every failed case gets a bug in the `Bug_Log` sheet with steps, expected and actual results and a screenshot in `/evidence` |
| Regression | After a defect is marked fixed, its test case and the related Critical/High cases are re-run |

## 5. Test environment

| Item | Value |
|---|---|
| Operating system | Windows 10 |
| Browser | Google Chrome (latest stable) |
| Network | Stable internet connection |
| Test data | Throw-away accounts with example.com email addresses; dummy card number 4111 1111 1111 1111 |

Update the table if you test on a different system or browser.

## 6. Assumptions and constraints

- The website is a shared public site that can change or be reset without notice; behaviour may differ between runs.
- Signup emails must be unique, so data from earlier runs can conflict with new runs.
- Expected results come from common e-commerce behaviour and from the visible behaviour of the site. Where the correct behaviour is unclear, the test case says to record the actual behaviour and decide afterwards whether it is a defect.

## 7. Defect severity and priority

| Severity | Meaning |
|---|---|
| Critical | Blocks the purchase flow or causes data loss / wrong payment |
| High | Major feature fails with no reasonable workaround |
| Medium | Feature works partly or a workaround exists |
| Low | Cosmetic or wording issue |

Priority (High / Medium / Low) states how soon the defect should be fixed and is set independently of severity.

## 8. Entry criteria

- Requirements and test cases are prepared and reviewed.
- The website is reachable and the browser/OS match section 5.
- Test data (section 5) is ready.

## 9. Exit criteria

- All Critical and High priority test cases are executed.
- At least 95% of all test cases are executed.
- Every failed test case has a bug in `Bug_Log` with evidence.
- The test summary report is completed from the tracker dashboard.

## 10. Deliverables

Requirements, user stories with acceptance criteria, test scenarios, test cases, requirements traceability matrix, bug log, execution dashboard, test summary report.

## 11. Risks

| Risk | Mitigation |
|---|---|
| Site is unavailable or slow | Re-run later and mark affected cases `Blocked` with a comment |
| Site data changes between runs | Record the date of each execution and re-check the Expected Result before logging a bug |
| Unique-email conflicts | Increment the number in the test email on every run |
