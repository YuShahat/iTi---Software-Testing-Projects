# Test Summary Report

| | |
|---|---|
| **Project** | Manual testing of the Automation Exercise website |
| **Tested by** | Youssef Shahat |
| **Environment** | Windows 10, Google Chrome (latest) |
| **Test period** | _add the execution dates_ |

The figures below match the **Dashboard** sheet of `docs/05_Test_Execution/Test_Execution_Tracker.xlsx`.

## Execution results

| Metric | Value |
|---|---|
| Total test cases | 95 |
| Executed | 16 |
| Passed | 13 |
| Failed | 3 |
| Blocked | 0 |
| Not executed | 79 |
| Pass rate (of executed) | 81% |

## Results by module

| Module | Total | Passed | Failed | Blocked | Not executed |
|---|---|---|---|---|---|
| Registration | 15 | 2 | 0 | 0 | 13 |
| Login & Logout | 14 | 3 | 1 | 0 | 10 |
| Products | 13 | 1 | 0 | 0 | 12 |
| Search | 11 | 2 | 0 | 0 | 9 |
| Cart | 14 | 1 | 1 | 0 | 12 |
| Checkout | 15 | 2 | 1 | 0 | 12 |
| Contact Us | 13 | 2 | 0 | 0 | 11 |

## Defects

6 defects were logged, all currently Open: Critical 1, High 2, Medium 2, Low 1. Details, steps and expected/actual results are in the `Bug_Log` sheet.

| ID | Title | Module | Severity | Related test |
|---|---|---|---|---|
| BUG-001 | Login accepts invalid email format | Login & Logout | Medium | TC-LOG-008 |
| BUG-002 | Cart total not updated after removing an item | Cart | High | TC-CRT-009 |
| BUG-003 | Expired card accepted at payment | Checkout | Critical | TC-CHK-010 |
| BUG-004 | Invalid credentials show an unclear error message | Login & Logout | Medium | TC-LOG-002 |
| BUG-005 | Search with no match shows an unclear empty state | Search | Low | TC-SRC-004 |
| BUG-006 | Required-field validation is inconsistent at checkout | Checkout | High | TC-CHK-007 |

## Requirements coverage

12 of the 16 requirements have at least one test case executed, and none has all its test cases executed yet. See the `RTM` sheet.

## Conclusion

Test design is complete (95 test cases), but execution is partial: 16 of 95 test cases have been run. The exit criteria in the test plan (all Critical/High cases executed, at least 95% of cases executed) are not met yet. Among the executed cases, one Critical defect was found - an expired card is accepted at payment (BUG-003) - and the Cart total is not updated after removing an item (BUG-002). The checkout flow should not be considered release-ready until these are fixed and retested.

## Next steps

1. Execute the remaining 79 test cases and record the results in the tracker.
2. Add screenshots for BUG-001 to BUG-006 in the `evidence` folder and fill the Evidence column.
3. Retest the failed cases after the defects are fixed.
