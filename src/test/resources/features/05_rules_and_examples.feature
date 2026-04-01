Feature: Rule and Example keywords (Gherkin 6+)
  Rules group related scenarios; each Example is one executable scenario.

  Rule: Read operations should return HTTP 200

    Example: Retrieve a todo item
      Given the JSONPlaceholder API base URL is configured
      When I send GET "/todos/1"
      Then the response status should be 200

    Example: Retrieve albums
      Given the JSONPlaceholder API base URL is configured
      When I send GET "/albums"
      Then the response status should be 200
