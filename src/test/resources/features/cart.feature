Feature: Shopping Cart
  As a customer
  I want to manage items in my shopping cart
  So that I can see accurate quantities, subtotals, discounts, and shipping costs before checkout

  Background:
    Given the customer has an empty shopping cart

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"
    And the cart subtotal should be $2.00

  @regression
  Scenario: Add the same item twice to increase quantity
    When the customer adds 2 "Notebook" to the cart
    And the customer adds 3 "Notebook" to the cart
    Then the cart should contain 5 "Notebook"
    And the cart subtotal should be $25.00

  @regression
  Scenario: Remove an item from the cart
    Given the customer adds 1 "Backpack" to the cart
    When the customer removes "Backpack" from the cart
    Then the cart should be empty

  @smoke
  Scenario: Empty cart total is zero
    Then the cart subtotal should be $0.00
    But shipping should be $0.00

  @regression
  Scenario: Subtotal of mixed items using a Data Table
    When the customer adds these items
      | item     | quantity |
      | Pen      | 2        |
      | Notebook | 1        |
      | Backpack | 1        |
    Then the cart subtotal should be $49.00

  @smoke
  Scenario: Shipping is charged when discounted subtotal is under fifty dollars
    When the customer adds 1 "Backpack" to the cart
    Then the cart subtotal should be $40.00
    And shipping should be $5.00

  @smoke
  Scenario: Shipping is free when discounted subtotal is fifty dollars or more
    When the customer adds 1 "Headphones" to the cart
    Then the cart subtotal should be $60.00
    But shipping should be $0.00

  @negative
  Scenario: Refuse adding an item with quantity zero
    When the customer tries to add 0 "Pen" to the cart
    Then an error should occur with message "Quantity must be at least 1"

  @negative
  Scenario: Refuse adding an eleventh unit of the same item
    Given the customer adds 10 "Pen" to the cart
    When the customer tries to add 1 "Pen" to the cart
    Then an error should occur with message "Cannot have more than 10 of Pen"

  @negative
  Scenario: Removed item must not appear in the cart
    Given the customer adds 1 "Notebook" to the cart
    When the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @regression
  Scenario Outline: Apply discount codes and verify shipping boundaries
    When the customer adds <qty1> "<item1>" to the cart
    And the customer adds <qty2> "<item2>" to the cart
    And the customer applies discount code "<code>"
    Then the discounted subtotal should be $<expectedDiscounted>
    And shipping should be $<expectedShipping>

    Examples:
      | qty1 | item1      | qty2 | item2    | code   | expectedDiscounted | expectedShipping |
      | 1    | Backpack   | 2    | Notebook | SAVE10 | 45.00              | 5.00             |
      | 1    | Headphones | 1    | Pen      | SAVE10 | 55.80              | 0.00             |
      | 2    | Backpack   | 3    | Notebook | SAVE20 | 95.00              | 0.00             |
      | 1    | Headphones | 1    | Backpack | SAVE20 | 80.00              | 0.00             |
      | 1    | Backpack   | 2    | Notebook | NONE   | 50.00              | 0.00             |
      | 2    | Backpack   | 1    | Notebook | SAVE10 | 76.50              | 0.00             |

  @negative
  Scenario: Refuse invalid discount code
    When the customer adds 1 "Backpack" to the cart
    And the customer applies discount code "INVALID"
    Then an error should occur with message "Invalid code"