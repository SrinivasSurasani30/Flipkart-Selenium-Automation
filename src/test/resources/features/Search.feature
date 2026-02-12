Feature: Flipkart Search Functionality

  Scenario: Verify search box accepts input
    Given user is on Flipkart home page
    When user searches for "iphone"
    Then search input should contain "iphone"

  Scenario: Verify search results page is displayed
    Given user is on Flipkart home page
    When user searches for "iphone"
    Then search results page should be displayed

  Scenario: Verify search results contain searched keyword
    Given user is on Flipkart home page
    When user searches for "iphone"
    Then search results should contain "iphone"

  Scenario: Verify multiple products are displayed
    Given user is on Flipkart home page
    When user searches for "iphone"
    Then multiple products should be displayed

  Scenario: Verify user can click a product from results
    Given user is on Flipkart home page
    When user searches for "iphone"
    Then user should be able to click a product
