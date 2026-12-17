Feature: User registration

  Background:
    Given the user is on the Ndosi website

  Scenario Outline:Validate user registration with positive and negative inputs
    When the user clicks on the login button
    And the user clicks on the sign up button
    And the user enters the first name "<firstName>"
    And the user enters the last name "<lastName>"
    And the user enters the registration email "<email>"
    And the user enters password "<password>"
    And the user enters confirm password "<confirmPassword>"
    And the user selects a group "<group>"
    And the user clicks on the register button
    Then the user should receive a message "<message>"
    Examples:
      | firstName | lastName | email                  | password     | confirmPassword | group                 | message                                                                      |
      | John      | Doe      | john.doe@example.com   | password123! | password123!    | 1st Group 2026 (2026) | Registration submitted successfully. Your account is pending admin approval. |
      | Jane      |          | jane.smith@example.com | password456! | password456!    | 1st Group 2026 (2026) | Please fill in all fields                                                    |
      | Mpume     | Johnson  | johnson@example.com    | password789! | password89!    | 1st Group 2026 (2026) | Passwords do not match!                                                      |
