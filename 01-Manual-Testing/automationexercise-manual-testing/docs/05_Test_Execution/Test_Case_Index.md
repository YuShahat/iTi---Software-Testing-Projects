# Test Case Index

Quick overview for readers on GitHub. The full test cases (preconditions, steps, data, expected results) and the execution results are in `Test_Execution_Tracker.xlsx`.

Total: **95 test cases**.

## Registration (15)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-REG-001 | Register a new user with all mandatory fields | Positive | High |
| TC-REG-002 | Register with newsletter and special-offers checkboxes selected | Positive | Medium |
| TC-REG-003 | Signup with name and email both empty | Negative | High |
| TC-REG-004 | Signup with name filled and email empty | Negative | Medium |
| TC-REG-005 | Create account with the password field empty | Negative | High |
| TC-REG-006 | Create account with each other mandatory field left empty in turn | Negative | Medium |
| TC-REG-007 | Signup with an email that is already registered | Negative | High |
| TC-REG-008 | Signup with an existing email written in a different letter case | Negative | Medium |
| TC-REG-009 | Signup with an email that has no '@' | Negative | High |
| TC-REG-010 | Signup with an email that has no domain | Negative | Medium |
| TC-REG-011 | Signup with leading and trailing spaces around a valid email | Boundary | Medium |
| TC-REG-012 | Signup with a 255-character name | Boundary | Medium |
| TC-REG-013 | Signup with an Arabic name | Positive | Low |
| TC-REG-014 | Script tag entered in the signup name field | Negative | Medium |
| TC-REG-015 | Delete the account while logged in | Positive | High |

## Login & Logout (14)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-LOG-001 | Login with valid email and password | Positive | High |
| TC-LOG-002 | Login with a valid email and a wrong password | Negative | High |
| TC-LOG-003 | Login with an unregistered email | Negative | High |
| TC-LOG-004 | Login with both email and password invalid | Negative | Medium |
| TC-LOG-005 | Login with an empty email | Negative | Medium |
| TC-LOG-006 | Login with an empty password | Negative | Medium |
| TC-LOG-007 | Login with both fields empty | Negative | Medium |
| TC-LOG-008 | Login with an email that has no '@' | Negative | Medium |
| TC-LOG-009 | Password field masks the typed characters | UI | Medium |
| TC-LOG-010 | SQL injection string entered as the login email | Negative | Medium |
| TC-LOG-011 | Logout from the Home page | Positive | High |
| TC-LOG-012 | Browser Back after logout does not restore the logged-in state | Negative | Medium |
| TC-LOG-013 | Session stays active while navigating between pages | Positive | High |
| TC-LOG-014 | Login with the email in a different letter case | Boundary | Low |

## Products (13)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-PRD-001 | All Products page loads and lists products | Positive | High |
| TC-PRD-002 | Product cards show image, price and name | UI | Medium |
| TC-PRD-003 | Open the product details page | Positive | High |
| TC-PRD-004 | Details page data matches the list card | Positive | Medium |
| TC-PRD-005 | Open a product details page with a non-existent product id | Negative | Low |
| TC-PRD-006 | Submit a review with valid data | Positive | Medium |
| TC-PRD-007 | Submit a review with the required fields empty | Negative | Medium |
| TC-PRD-008 | Filter by category: Women > Dress | Positive | High |
| TC-PRD-009 | Filter by category: Men > Tshirts | Positive | Medium |
| TC-PRD-010 | Switch from one category to another | Positive | Medium |
| TC-PRD-011 | Filter by brand: Polo | Positive | High |
| TC-PRD-012 | Switch from one brand to another | Positive | Medium |
| TC-PRD-013 | Products page layout at mobile width | UI | Low |

## Search (11)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-SRC-001 | Search for an existing product | Positive | High |
| TC-SRC-002 | Search is not case sensitive | Positive | Medium |
| TC-SRC-003 | Search with a partial keyword | Positive | Medium |
| TC-SRC-004 | Search with a keyword that matches nothing | Negative | Medium |
| TC-SRC-005 | Search with an empty keyword | Negative | Medium |
| TC-SRC-006 | Search with a single character | Boundary | Low |
| TC-SRC-007 | Search with special characters | Negative | Medium |
| TC-SRC-008 | Script tag entered in the search box | Negative | Medium |
| TC-SRC-009 | Search with a 500-character keyword | Boundary | Low |
| TC-SRC-010 | Add a product from the search results to the cart | Positive | Medium |
| TC-SRC-011 | Search with leading and trailing spaces | Boundary | Low |

## Cart (14)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-CRT-001 | Add one product from the product list | Positive | High |
| TC-CRT-002 | Add two different products | Positive | High |
| TC-CRT-003 | Add a product with quantity 4 from the details page | Positive | High |
| TC-CRT-004 | Add a product with quantity 0 | Boundary | Medium |
| TC-CRT-005 | Add a product with a negative quantity | Boundary | Medium |
| TC-CRT-006 | Add a product with a very large quantity | Boundary | Medium |
| TC-CRT-007 | Add the same product twice | Positive | Medium |
| TC-CRT-008 | Cart line totals and prices are correct | Positive | High |
| TC-CRT-009 | Remove one product from the cart | Positive | High |
| TC-CRT-010 | Remove all products from the cart | Positive | Medium |
| TC-CRT-011 | Cart content survives a page refresh | Positive | Medium |
| TC-CRT-012 | Cart content after logging in | Positive | Medium |
| TC-CRT-013 | Guest clicks Proceed To Checkout | Positive | High |
| TC-CRT-014 | Open the cart page with an empty cart | Negative | Low |

## Checkout (15)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-CHK-001 | End-to-end purchase with valid payment details | Positive | Critical |
| TC-CHK-002 | Delivery address matches the registration data | Positive | High |
| TC-CHK-003 | Billing address is shown and matches the delivery address | Positive | Medium |
| TC-CHK-004 | Order review matches the cart | Positive | High |
| TC-CHK-005 | Comment text is accepted | Positive | Low |
| TC-CHK-006 | Pay with all payment fields empty | Negative | High |
| TC-CHK-007 | Pay with one payment field empty at a time | Negative | High |
| TC-CHK-008 | Pay with letters in the card number | Negative | High |
| TC-CHK-009 | Pay with a card number that is too short | Boundary | Medium |
| TC-CHK-010 | Pay with an expired card | Negative | High |
| TC-CHK-011 | Pay with an invalid CVC | Boundary | Medium |
| TC-CHK-012 | Order confirmation page and invoice download | Positive | High |
| TC-CHK-013 | Cart is empty after a successful order | Positive | Medium |
| TC-CHK-014 | Refreshing the confirmation page does not repeat the order | Negative | Medium |
| TC-CHK-015 | Open the checkout page with an empty cart | Negative | Medium |

## Contact Us (13)

| ID | Title | Type | Priority |
|---|---|---|---|
| TC-CON-001 | Submit the form with valid data and no attachment | Positive | High |
| TC-CON-002 | Submit the form with a small attachment | Positive | Medium |
| TC-CON-003 | Submit with the name empty | Negative | High |
| TC-CON-004 | Submit with the email empty | Negative | High |
| TC-CON-005 | Submit with the subject empty | Negative | Medium |
| TC-CON-006 | Submit with the message empty | Negative | High |
| TC-CON-007 | Submit with an invalid email format | Negative | High |
| TC-CON-008 | Cancel the confirmation dialog | Negative | Medium |
| TC-CON-009 | Upload an executable file | Negative | Medium |
| TC-CON-010 | Submit a very long message | Boundary | Low |
| TC-CON-011 | Special characters and a script tag in the message | Negative | Medium |
| TC-CON-012 | Home button after a successful submission | Positive | Low |
| TC-CON-013 | Contact Us form fields and labels | UI | Low |

## Distribution

| Type | Count |
|---|---|
| Boundary | 12 |
| Negative | 39 |
| Positive | 40 |
| UI | 4 |

| Priority | Count |
|---|---|
| Critical | 1 |
| High | 34 |
| Medium | 48 |
| Low | 12 |
