# Requirements

Application under test: **Automation Exercise** (https://automationexercise.com), a public practice e-commerce website.

The requirements below were derived by exploring the website's features. They describe the behaviour the tests check; they are not an official specification from the site owner.

## Functional requirements

| ID | Module | Requirement |
|---|---|---|
| REQ-REG-01 | Registration | A new visitor can create an account by providing a name, an email and the account details. |
| REQ-REG-02 | Registration | The system rejects registration with an email address that is already registered. |
| REQ-REG-03 | Registration | A logged-in user can delete their own account. |
| REQ-LOG-01 | Login & Logout | A registered user can log in with a valid email and password and stays logged in while navigating. |
| REQ-LOG-02 | Login & Logout | The system rejects invalid or incomplete login credentials and shows an error. |
| REQ-LOG-03 | Login & Logout | A logged-in user can log out. |
| REQ-PRD-01 | Products | A user can browse the product list and open a product details page. |
| REQ-PRD-02 | Products | A user can filter products by category and by brand. |
| REQ-PRD-03 | Products | A user can submit a review for a product. |
| REQ-SRC-01 | Search | A user can search for products by keyword and see the matching results. |
| REQ-CRT-01 | Cart | A user can add products to the cart, from the list or from the details page, with a chosen quantity. |
| REQ-CRT-02 | Cart | A user can view the cart, see correct totals, remove products and proceed to checkout. |
| REQ-CHK-01 | Checkout | A logged-in user can review the delivery address and the order, and place the order. |
| REQ-CHK-02 | Checkout | Payment details are validated and an order is confirmed only after a successful payment. |
| REQ-CON-01 | Contact Us | A user can submit the Contact Us form (optionally with an attachment) and gets a success message. |
| REQ-CON-02 | Contact Us | The Contact Us form validates required fields and the email format. |

## Out of scope

- Real payment processing (the checkout is exercised with dummy card data only).
- API testing, performance testing and security testing beyond basic input checks.
- Subscription box, video tutorials and the Test Cases / API Testing pages of the site.

## Requirements traceability

Every requirement maps to at least one scenario and one test case. The live version, with execution results, is the `RTM` sheet of the tracker workbook.

| Requirement | User story | Scenarios | Test cases |
|---|---|---|---|
| REQ-REG-01 | US-REG-01 | TS-REG-01, TS-REG-02, TS-REG-04 | TC-REG-001, TC-REG-002, TC-REG-003, TC-REG-004, TC-REG-005, TC-REG-006, TC-REG-009, TC-REG-010, TC-REG-011, TC-REG-012, TC-REG-013, TC-REG-014 |
| REQ-REG-02 | US-REG-01 | TS-REG-03 | TC-REG-007, TC-REG-008 |
| REQ-REG-03 | US-REG-02 | TS-REG-05 | TC-REG-015 |
| REQ-LOG-01 | US-LOG-01 | TS-LOG-01, TS-LOG-05 | TC-LOG-001, TC-LOG-009, TC-LOG-013, TC-LOG-014 |
| REQ-LOG-02 | US-LOG-01 | TS-LOG-02, TS-LOG-03 | TC-LOG-002, TC-LOG-003, TC-LOG-004, TC-LOG-005, TC-LOG-006, TC-LOG-007, TC-LOG-008, TC-LOG-010 |
| REQ-LOG-03 | US-LOG-02 | TS-LOG-04 | TC-LOG-011, TC-LOG-012 |
| REQ-PRD-01 | US-PRD-01 | TS-PRD-01, TS-PRD-02 | TC-PRD-001, TC-PRD-002, TC-PRD-003, TC-PRD-004, TC-PRD-005, TC-PRD-013 |
| REQ-PRD-02 | US-PRD-02 | TS-PRD-03, TS-PRD-04 | TC-PRD-008, TC-PRD-009, TC-PRD-010, TC-PRD-011, TC-PRD-012 |
| REQ-PRD-03 | US-PRD-01 | TS-PRD-05 | TC-PRD-006, TC-PRD-007 |
| REQ-SRC-01 | US-SRC-01 | TS-SRC-01, TS-SRC-02, TS-SRC-03 | TC-SRC-001, TC-SRC-002, TC-SRC-003, TC-SRC-004, TC-SRC-005, TC-SRC-006, TC-SRC-007, TC-SRC-008, TC-SRC-009, TC-SRC-010, TC-SRC-011 |
| REQ-CRT-01 | US-CRT-01 | TS-CRT-01, TS-CRT-02 | TC-CRT-001, TC-CRT-002, TC-CRT-003, TC-CRT-004, TC-CRT-005, TC-CRT-006, TC-CRT-007 |
| REQ-CRT-02 | US-CRT-01 | TS-CRT-03, TS-CRT-04, TS-CRT-05 | TC-CRT-008, TC-CRT-009, TC-CRT-010, TC-CRT-011, TC-CRT-012, TC-CRT-013, TC-CRT-014 |
| REQ-CHK-01 | US-CHK-01 | TS-CHK-01, TS-CHK-02 | TC-CHK-001, TC-CHK-002, TC-CHK-003, TC-CHK-004, TC-CHK-005, TC-CHK-015 |
| REQ-CHK-02 | US-CHK-01 | TS-CHK-03, TS-CHK-04 | TC-CHK-006, TC-CHK-007, TC-CHK-008, TC-CHK-009, TC-CHK-010, TC-CHK-011, TC-CHK-012, TC-CHK-013, TC-CHK-014 |
| REQ-CON-01 | US-CON-01 | TS-CON-01, TS-CON-04 | TC-CON-001, TC-CON-002, TC-CON-008, TC-CON-009, TC-CON-010, TC-CON-011, TC-CON-012, TC-CON-013 |
| REQ-CON-02 | US-CON-01 | TS-CON-02, TS-CON-03 | TC-CON-003, TC-CON-004, TC-CON-005, TC-CON-006, TC-CON-007 |
