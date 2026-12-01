# User Stories and Acceptance Criteria

## Registration

### US-REG-01
**As a** new visitor, **I want to** create an account, **so that** I can place orders and manage my purchases.

Linked requirements: REQ-REG-01, REQ-REG-02

**Acceptance criteria**

- AC-REG-01-1: Signup requires a name and an email.
- AC-REG-01-2: The account form requires password, date of birth, name, address and contact details.
- AC-REG-01-3: An 'ACCOUNT CREATED!' confirmation is displayed after a successful registration.
- AC-REG-01-4: An already-registered email cannot be used again.
- AC-REG-01-5: After registration the user is logged in.

### US-REG-02
**As a** registered user, **I want to** delete my account, **so that** my personal data is removed when I no longer need the service.

Linked requirements: REQ-REG-03

**Acceptance criteria**

- AC-REG-02-1: A 'Delete Account' option is available when logged in.
- AC-REG-02-2: An 'ACCOUNT DELETED!' confirmation is displayed.
- AC-REG-02-3: The deleted account can no longer be used to log in.

## Login & Logout

### US-LOG-01
**As a** registered user, **I want to** log in with my email and password, **so that** I can access my account and continue shopping.

Linked requirements: REQ-LOG-01, REQ-LOG-02

**Acceptance criteria**

- AC-LOG-01-1: Valid credentials log the user in and show 'Logged in as <name>'.
- AC-LOG-01-2: Invalid credentials show an error message and keep the user logged out.
- AC-LOG-01-3: Empty fields and malformed emails are not submitted.
- AC-LOG-01-4: The password is masked while typing.
- AC-LOG-01-5: The user stays logged in while moving between pages.

### US-LOG-02
**As a** logged-in user, **I want to** log out, **so that** nobody else can use my account on a shared device.

Linked requirements: REQ-LOG-03

**Acceptance criteria**

- AC-LOG-02-1: A 'Logout' option is available when logged in.
- AC-LOG-02-2: After logout the user is taken to the Login page and is shown as logged out.

## Products

### US-PRD-01
**As a** customer, **I want to** browse products and read their details, **so that** I can decide what to buy.

Linked requirements: REQ-PRD-01, REQ-PRD-03

**Acceptance criteria**

- AC-PRD-01-1: Each product card shows image, price and name.
- AC-PRD-01-2: The details page shows name, category, price, availability, condition and brand.
- AC-PRD-01-3: A review can be submitted with name, email and review text.

### US-PRD-02
**As a** customer, **I want to** filter products by category and brand, **so that** I can find relevant products faster.

Linked requirements: REQ-PRD-02

**Acceptance criteria**

- AC-PRD-02-1: Selecting a category shows only products of that category.
- AC-PRD-02-2: Selecting a brand shows only products of that brand.
- AC-PRD-02-3: The page heading reflects the selected filter.

## Search

### US-SRC-01
**As a** customer, **I want to** search for a product by keyword, **so that** I can reach it without browsing the whole catalogue.

Linked requirements: REQ-SRC-01

**Acceptance criteria**

- AC-SRC-01-1: Matching products are listed under 'SEARCHED PRODUCTS'.
- AC-SRC-01-2: A keyword with no match shows an empty result without an error.
- AC-SRC-01-3: Search is not case sensitive.

## Cart

### US-CRT-01
**As a** customer, **I want to** manage the products in my cart, **so that** I can review and adjust my order before paying.

Linked requirements: REQ-CRT-01, REQ-CRT-02

**Acceptance criteria**

- AC-CRT-01-1: A product can be added from the list or from the details page.
- AC-CRT-01-2: The quantity chosen on the details page is used in the cart.
- AC-CRT-01-3: Each line total equals price x quantity.
- AC-CRT-01-4: A product can be removed from the cart.
- AC-CRT-01-5: A guest is asked to log in or register before checkout.

## Checkout

### US-CHK-01
**As a** logged-in customer, **I want to** complete my purchase, **so that** I receive my order.

Linked requirements: REQ-CHK-01, REQ-CHK-02

**Acceptance criteria**

- AC-CHK-01-1: The delivery and billing addresses are displayed for review.
- AC-CHK-01-2: The order review shows the products, quantities and total.
- AC-CHK-01-3: All payment fields are required and validated.
- AC-CHK-01-4: A confirmation message is shown after a successful payment.
- AC-CHK-01-5: An invoice can be downloaded.

## Contact Us

### US-CON-01
**As a** customer, **I want to** contact customer support, **so that** I can ask questions or report problems.

Linked requirements: REQ-CON-01, REQ-CON-02

**Acceptance criteria**

- AC-CON-01-1: Name, email, subject and message are required.
- AC-CON-01-2: The email format is validated.
- AC-CON-01-3: A file can optionally be attached.
- AC-CON-01-4: A success message is shown after submission.
