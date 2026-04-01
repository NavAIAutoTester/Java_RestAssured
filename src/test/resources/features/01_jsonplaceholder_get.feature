@smoke
Feature: JSONPlaceholder GET examples
  As an API consumer
  I want to read posts and comments
  So that I can validate responses with RestAssured

  Scenario: Fetch a single post by literal path
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/posts/1"
    Then the response status should be 200
    And the JSON path "userId" should equal integer 1
    And the JSON path "title" should exist

  Scenario: Fetch a post using a path parameter
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/posts/{id}" with path parameter "id" = 7
    Then the response status should be 200
    And the JSON path "id" should equal integer 7

  Scenario: Response time SLA check
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/posts/1"
    Then the response status should be 200
    And the response time should be below 15000 ms
