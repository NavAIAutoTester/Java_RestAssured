@regression
Feature: Background and DataTable
  Background steps run before each Scenario in this feature.

  Background:
    Given the JSONPlaceholder API base URL is configured

  Scenario: Query parameters from a DataTable
    When I send GET "/comments" with query parameters:
      | name  | value |
      | postId | 1    |
    Then the response status should be 200
    And the list at JSON path "$" should have size at least 1

  Scenario: List users returns an array
    When I send GET "/users"
    Then the response status should be 200
    And the list at JSON path "$" should have size at least 1
