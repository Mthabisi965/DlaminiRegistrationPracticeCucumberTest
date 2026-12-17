# Ndosi Registration Cucumber Tests

This project contains a Cucumber **Scenario Outline** for testing user
registration on the Ndosi website with both positive and negative test cases.

The outline runs the registration flow with different example data and checks
that the website displays the corresponding message for each case. The positive
case uses valid registration details, while the negative cases use invalid or
incomplete details. This verifies that the application responds with varied
messages according to the test input.

The scenarios and their example data are in
`src/test/resources/Registration.feature`; the Selenium step definitions are
in `src/test/java/registrationSteps.java`.
