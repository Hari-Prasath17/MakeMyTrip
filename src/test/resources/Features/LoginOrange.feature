Feature: Test the Login page

  Scenario Outline: Login with valid username and password
    Given User launches the browser
    And User navigates to OrangeHRM login page
    When User enters correct username "<UserName>"
    And User enters correct password "<PassWord>"
    And User enters login button
    Then User navigated towards home page
    Examples:
      | UserName | PassWord |
      | Admin    | admin123 |

  Scenario Outline: Login with Invalid username and password
    Given User launches the browser
    And User navigates to OrangeHRM login page
    When User enters incorrect username "<UserName>"
    And User enters incorrect password "<PassWord>"
    And User enters login button
    Then User must not navigated towards home page
    Examples:
      | UserName | PassWord |
      | Admin    | admins123|
      | admins   | admin123 |
      | admin1   | Admin12 |

  Scenario: Update with New Password
    Given User launches the browser
    And User navigates to OrangeHRM login page
    When User clicks on forgot password
    And User displayed with Reset password pop-up
    When User enter the existing username "Admin"
    And User clicks on Reset password button
    Then User displayed with confirmation pop-up