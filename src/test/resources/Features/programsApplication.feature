Feature: CRUD operation on Programs application

  Background: Navigate to Participants page
    Given User in the chrome browser and launch the application by using URL "http://epinhydw0087/programs/#/register"
    When user SignUp to application by entering Email as "Programs.Admin123@gmail.com" and password as "Programs@7025"
    And user SignIn to application by entering Email as "Programs.Admin123@gmail.com" and password as "Programs@7025"
    Then page title should be "Programs"
    When User clicks on menu options and navigate to participant page and select batch as Testings
    Then Participant page should be displayed and should contain header as "PARTICIPANTS"

   @Create
   Scenario: Add new participant data
    When User click on AddParticipant button and enter all the mandatory fields with valid values.
      | participantName |   participantEmail   |  gender   | status | isFaculty |   collegeName    |   mobile   |
      |     Mahadev     | Mahadev123@gmail.com |   MALE    | ACTIVE |   true    | Test Univeristy1 | 7676335566 |
    And  click on save button
    Then "Participant created successfully." message should be displayed  and take screenshot as "CreateParticipantData"

   @Read
   Scenario: Reading participant details from program portal
    When User will search the participant by using participant email as "Mahadev123@gmail.com" and take screenshot as "ReadParticipantData"
    Then verify participant data in API and DataBase

   @Update
   Scenario Outline: Modifying participant details
    When User will search the participant by using participant email as "<participantEmail>" and click on edit participants icon
    And User modify the participantName as "<participantName>", facultyStatus as "<faculty>", mobileNumber as "<mobile>" and click on save button and take screenshot as "UpdateParticipantData"
    Then verify participant data in API and DataBase

    Examples:
      | participantName |   participantEmail   | faculty |   mobile   |
      |    Mahadeva R   | Mahadev123@gmail.com |  false  | 9988776655 |


    @Delete
    Scenario: Deleting participant data
      When User will search the participant by using participant email as "Mahadev123@gmail.com" and click on delete participant icon
      And user will click on delete button
      Then "Participant deleted successfully." message should be displayed  and take screenshot as "DeleteParticipantData"
      And User will search the participant by using participant email as "Mahadev123@gmail.com" and empty table should be displayed with message "No matching records found"