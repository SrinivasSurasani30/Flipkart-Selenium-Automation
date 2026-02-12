Feature: Product Sorting Module

Scenario: Sort products by Price Low to High
  Given user is on product listing page
  When user sorts products by price low to high
  Then sorting should be applied correctly

Scenario: Sort products by Price High to Low
  Given user is on product listing page
  When user sorts products by price high to low
  Then sorting should be applied correctly

Scenario: Sort products by Popularity
  Given user is on product listing page
  When user sorts products by popularity
  Then sorting should be applied correctly

Scenario: Verify sorting reflects correctly in product list
  Given user is on product listing page
  When user sorts products by price low to high
  Then sorting should be applied correctly
