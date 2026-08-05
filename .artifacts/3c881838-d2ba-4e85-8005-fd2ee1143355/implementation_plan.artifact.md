# Direct-Buy Goods Portal Transformation

This plan overhauls the acquisition flow for assets. We are moving from a "Deposit & Spend" model to a "Direct Purchase" model using Paystack, with improved naming and categorization.

## Proposed Changes

### 1. Direct Purchase Flow
- **Remove "Deposit"**: The concept of a central balance for buying is being removed. Users buy goods directly.
- **Paystack Integration**: The "Buy" button on any item will now immediately trigger the Paystack checkout with the item's price locked.
- **Transaction-Locked Assets**: An item is only added to the "My Assets" list and begins yielding profit after a successful Paystack `callback`.

### 2. Nice Naming & Categorization
- **Human-Friendly Names**: Replacing sequential codes (e.g., #101) with descriptive names like "Strategic Petroleum Reserve", "Ethereum Validator Node", "Savannah Coffee Export", etc.
- **Enhanced Grouping**: Refining the category tabs for smoother navigation between different types of goods.

### 3. Financial Branding & Aesthetics
- **Live Logo**: Finalizing the animated CSS "G-Coin" in the header.
- **Matrix Grid Background**: Ensuring the financial grid background is consistently applied.
- **Beautiful Typing**: Maintaining the high-contrast colored text effect for user inputs.

## Verification Plan

### Manual Verification
- **Purchase Test**: Click "Buy" on an item and verify the Paystack popup shows the correct item price immediately.
- **Success Logic**: Complete a simulated Paystack payment and verify the item appears in the "Assets" tab and "Total Capital" increases (if applicable, or just the asset list grows).
- **Visual Check**: Verify no more "#101" strings exist in the catalog.
