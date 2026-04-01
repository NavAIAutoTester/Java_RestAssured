Feature: JSONPlaceholder write operations (mock)
  Creating and updating resources demonstrates POST, PUT, PATCH, DELETE with RestAssured.

  Scenario: Create a post with JSON body (DocString)
    Given the JSONPlaceholder API base URL is configured
    And the request content type is JSON
    When I send POST "/posts" with body:
      """
      {
        "title": "RestAssured + Cucumber",
        "body": "BDD API tests",
        "userId": 1
      }
      """
    Then the response status should be 201
    And the JSON path "id" should exist

  Scenario: Update a post with PUT
    Given the JSONPlaceholder API base URL is configured
    And the request content type is JSON
    When I send PUT "/posts/1" with body:
      """
      {
        "id": 1,
        "title": "updated",
        "body": "content",
        "userId": 1
      }
      """
    Then the response status should be 200
    And the JSON path "title" should equal string "updated"

  Scenario: Partial update with PATCH
    Given the JSONPlaceholder API base URL is configured
    And the request content type is JSON
    When I send PATCH "/posts/1" with body:
      """
      { "title": "patched title" }
      """
    Then the response status should be 200

  Scenario: Delete a post
    Given the JSONPlaceholder API base URL is configured
    When I send DELETE "/posts/1"
    Then the response status should be 200
