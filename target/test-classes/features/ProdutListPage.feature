Feature: Product List page feature
Background:
  Given user is on login page
  When user enters username "standard_user"
  And user enters password "secret_sauce"
  And click on login button

@AddToCart
Scenario: Verify products on Product List page 
Given user is on login page
Given user is on Product List page
Then product list should be displayed

@AddToCart
Scenario: Add product to cart and navigate to cart page
Given user is on Product List page
When user adds product to the cart
Then cart icon should display item count as 1
When user clicks on cart icon
