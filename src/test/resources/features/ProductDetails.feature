Feature: Flipkart Product Details Page

  Scenario: Click on a product and navigate to product details page
    Given user opens Flipkart application
    And user clicks on a product
    Then product title should be displayed

  Scenario: Verify product title is displayed
    Given user opens Flipkart application
    And user clicks on a product
    Then product title should be displayed

  Scenario: Verify product price is displayed
    Given user opens Flipkart application
    And user clicks on a product
    Then product price should be displayed

  Scenario: Verify product images are displayed
    Given user opens Flipkart application
    And user clicks on a product
    Then product images should be displayed

  Scenario: Verify product description section is visible
    Given user opens Flipkart application
    And user clicks on a product
    Then product description should be visible