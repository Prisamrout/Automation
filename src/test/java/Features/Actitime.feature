
   Feature: Actitime Features
     Background:
       Given User has already logged into the application
       |Username|Password|
       |ppsam1225@gmail.com|ppsam@1234|


    Scenario: Actitime page titile
      When User gets the title of the page
      Then Page title should be "actiTIME -  Login"

      Scenario: Actitime Fetaures count
        Given User is on Actitime home page
        Then User gets the home page section
        |Time-Track|
        |Task|
        |Reports|
        |Users|
        |Corporate Calendar|
        |List Management   |
        |Settings          |

      And Actitime features count should be 7
