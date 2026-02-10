Feature: cart page feature

Background:
  Given user is on login page
  When user enters username "standard_user"
  And user enters password "secret_sauce"
  And click on login button
  Given user is on Product List page
  When user adds product to the cart
  Then cart icon should display item count as 1
  When user clicks on cart icon
  
@sanity
Scenario: Verify added product in cart page
  When user clicks on cart icon
  Then user should be redirected to cart page
  And cart page should display added product
  And product price should be correct
  And product quantity should be 1