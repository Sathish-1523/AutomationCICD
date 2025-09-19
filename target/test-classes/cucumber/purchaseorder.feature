@tag 
Feature: purchase the order from Ecommerce website 


Background:
Given  i landing on Ecommerce page

@tag2
Scenario Outline: positive test for submitting the order
Given logged in with <username> and <password>
When i add the product "ZARA COAT 3" to cart
And checkout <productname> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page 


      
      Examples:
  | username                     |password          | 
  |sathish15@gmail.com          |Sathish23        | 
 