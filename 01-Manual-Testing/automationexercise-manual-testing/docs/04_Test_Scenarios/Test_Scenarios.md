# Test Scenarios

31 scenarios cover 16 requirements. Each scenario is broken down into test cases in `docs/05_Test_Execution/Test_Execution_Tracker.xlsx`.

## Registration

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-REG-01 | REQ-REG-01 | Register a new user with valid details | TC-REG-001, TC-REG-002, TC-REG-012, TC-REG-013 |
| TS-REG-02 | REQ-REG-01 | Validate mandatory fields during registration | TC-REG-003, TC-REG-004, TC-REG-005, TC-REG-006, TC-REG-014 |
| TS-REG-03 | REQ-REG-02 | Reject registration with an already-registered email | TC-REG-007, TC-REG-008 |
| TS-REG-04 | REQ-REG-01 | Validate email format during signup | TC-REG-009, TC-REG-010, TC-REG-011 |
| TS-REG-05 | REQ-REG-03 | Delete a registered account | TC-REG-015 |

## Login & Logout

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-LOG-01 | REQ-LOG-01 | Log in with valid credentials | TC-LOG-001 |
| TS-LOG-02 | REQ-LOG-02 | Log in with invalid credentials | TC-LOG-002, TC-LOG-003, TC-LOG-004, TC-LOG-010 |
| TS-LOG-03 | REQ-LOG-02 | Log in with empty or malformed input | TC-LOG-005, TC-LOG-006, TC-LOG-007, TC-LOG-008 |
| TS-LOG-04 | REQ-LOG-03 | Log out | TC-LOG-011, TC-LOG-012 |
| TS-LOG-05 | REQ-LOG-01 | Session and credential handling | TC-LOG-009, TC-LOG-013, TC-LOG-014 |

## Products

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-PRD-01 | REQ-PRD-01 | View the product list | TC-PRD-001, TC-PRD-002, TC-PRD-013 |
| TS-PRD-02 | REQ-PRD-01 | View product details | TC-PRD-003, TC-PRD-004, TC-PRD-005 |
| TS-PRD-03 | REQ-PRD-02 | Filter products by category | TC-PRD-008, TC-PRD-009, TC-PRD-010 |
| TS-PRD-04 | REQ-PRD-02 | Filter products by brand | TC-PRD-011, TC-PRD-012 |
| TS-PRD-05 | REQ-PRD-03 | Submit a product review | TC-PRD-006, TC-PRD-007 |

## Search

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-SRC-01 | REQ-SRC-01 | Search for existing products | TC-SRC-001, TC-SRC-002, TC-SRC-003, TC-SRC-010 |
| TS-SRC-02 | REQ-SRC-01 | Search with no matching product | TC-SRC-004, TC-SRC-005 |
| TS-SRC-03 | REQ-SRC-01 | Search input edge cases | TC-SRC-006, TC-SRC-007, TC-SRC-008, TC-SRC-009, TC-SRC-011 |

## Cart

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-CRT-01 | REQ-CRT-01 | Add products to the cart | TC-CRT-001, TC-CRT-002, TC-CRT-007 |
| TS-CRT-02 | REQ-CRT-01 | Quantity handling on the details page | TC-CRT-003, TC-CRT-004, TC-CRT-005, TC-CRT-006 |
| TS-CRT-03 | REQ-CRT-02 | Verify cart contents and totals | TC-CRT-008 |
| TS-CRT-04 | REQ-CRT-02 | Remove products from the cart | TC-CRT-009, TC-CRT-010 |
| TS-CRT-05 | REQ-CRT-02 | Cart persistence and checkout access | TC-CRT-011, TC-CRT-012, TC-CRT-013, TC-CRT-014 |

## Checkout

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-CHK-01 | REQ-CHK-01 | Place an order as a logged-in user | TC-CHK-001, TC-CHK-015 |
| TS-CHK-02 | REQ-CHK-01 | Verify address and order review | TC-CHK-002, TC-CHK-003, TC-CHK-004, TC-CHK-005 |
| TS-CHK-03 | REQ-CHK-02 | Validate payment details | TC-CHK-006, TC-CHK-007, TC-CHK-008, TC-CHK-009, TC-CHK-010, TC-CHK-011 |
| TS-CHK-04 | REQ-CHK-02 | Order confirmation and invoice | TC-CHK-012, TC-CHK-013, TC-CHK-014 |

## Contact Us

| Scenario | Requirement | Title | Test cases |
|---|---|---|---|
| TS-CON-01 | REQ-CON-01 | Submit the Contact Us form successfully | TC-CON-001, TC-CON-002, TC-CON-008, TC-CON-012, TC-CON-013 |
| TS-CON-02 | REQ-CON-02 | Validate required fields | TC-CON-003, TC-CON-004, TC-CON-005, TC-CON-006 |
| TS-CON-03 | REQ-CON-02 | Validate email format | TC-CON-007 |
| TS-CON-04 | REQ-CON-01 | Attachment and message edge cases | TC-CON-009, TC-CON-010, TC-CON-011 |

