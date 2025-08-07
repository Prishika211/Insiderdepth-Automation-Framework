@api
Feature: Register User

  @smoke
  Scenario: Register a new user with valid details
    Given a new user with valid email, username and password
    When the user submits a "registration" request
    Then the response status code should be 201

  @regression
  Scenario: Register a new user with valid details
    Given a new user with valid email, username and password
    When the user submits a "registration" request
    Then the response status code should be 201
    And the response should contain a success message
    And the response should include a valid access token
    And the response should match the "user registration" JSON schema

  @regression
  Scenario Outline: Attempt to register a user with invalid or duplicate data
    Given a new user with email "<email>", username "<username>" and password "<password>"
    When the user submits a "registration" request
    Then the response status code should be <statusCode>
    And the response should contain an error message "<errorMessage>"
    And the response should match the error response JSON schema

    Examples:
      | email                | username                                                            | password    | statusCode | errorMessage                                |
      | invalid_email.com    | testuser                                                            | P@ssw0rd123 | 400        | Invalid email format                        |
      | john@example         | testuser                                                            | P@ssw0rd123 | 400        | Invalid email format                        |
      | johnexample          | testuser                                                            | P@ssw0rd123 | 400        | Invalid email format                        |
      | johnexample.com      | testuser                                                            | P@ssw0rd123 | 400        | Invalid email format                        |
      |                      | testuser                                                            | P@ssw0rd123 | 400        | Email is required                           |
      | @empty               | testuser                                                            | P@ssw0rd123 | 400        | Email is required                           |
      | testuser@example.com | te                                                                  | P@ssw0rd123 | 400        | Username must be at least 3 characters long |
      | testuser@example.com | ahahahhfjdahfajhdfahfjahfjhajfhadhfjahdfjhjsahjfdjahfdfjhjafhjsfjah | P@ssw0rd123 | 400        | Username must be at most 30 characters long |
      | johnexample.com      |                                                                     | P@ssw0rd123 | 400        | Username is required                        |
      | johnexample.com      | @empty                                                              | P@ssw0rd123 | 400        | Username is required                        |

  @regression
  Scenario Outline: Attempt to register a user with invalid password
    Given a new user with email "<email>", username "<username>" and password "<password>"
    When the user submits a "registration" request
    Then the response status code should be 400
    And the response should contain an error message "<errorMessage>"
    And the response should match the error response JSON schema

    Examples:
      | email            | username | password      | errorMessage                                                                                                               |
      | john@example.com | jonh12   | weak          | Password must be at least 8 characters long                                                                                |
      | john@example.com | jonh12   | SH@123        | Password must be at least 8 characters long                                                                                |
      | john@example.com | jonh12   | securepass123 | Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character (@$!%*?&) |
      | john@example.com | jonh12   | SECURE@123    | Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character (@$!%*?&) |
      | john@example.com | jonh12   | secure@pass   | Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character (@$!%*?&) |
      | john@example.com | jonh12   | Secure123     | Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character (@$!%*?&) |

