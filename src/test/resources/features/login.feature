Feature: Login feature

  Scenario:
    Given I open browser
    And I open Login page
    When I enter email "ashur.yonan@testpro.io"
    And I enter password "3Jedii327!"
    And I submit
    Then I am logged in