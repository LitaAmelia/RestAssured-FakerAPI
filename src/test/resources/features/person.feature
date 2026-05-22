Feature: Verify Person API

  Scenario: Verify persons data

    Given User gets persons data with:
      | quantity       | 10         |
      | gender         | male       |
      | birthday_start | 1990-01-01 |
      | birthday_end   | 2000-12-31 |

    Then Total data should be 10
    And All genders should be "male"
    And All birthdays should be between "1990-01-01" and "2000-12-31"