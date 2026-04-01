Feature: JSONPlaceholder users
  User resources illustrate nested JSON fields and string equality on email.

  Scenario: Fetch user 1 and verify email
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/users/1"
    Then the response status should be 200
    And the JSON path "email" should equal string "Sincere@april.biz"

  Scenario: User list returns multiple entries
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/users"
    Then the response status should be 200
    And the list at JSON path "$" should have size at least 5
