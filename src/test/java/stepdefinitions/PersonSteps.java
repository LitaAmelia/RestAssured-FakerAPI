package stepdefinitions;

import config.ConfigManager;
import controller.PersonController;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import model.PersonRequest;
import model.PersonResponse;
import view.PersonAssertions;

import java.util.Map;

public class PersonSteps {

    private Response response;
    private PersonResponse personResponse;
    private PersonRequest request;

    @Given("User gets persons data with:")
    public void getPersonsData(DataTable table) {
        System.out.println("BASE_URL=" + ConfigManager.getBaseUrl());

        Map<String, String> data =
                table.asMap(String.class, String.class);

        request = new PersonRequest(
                data.get("quantity"),
                data.get("gender"),
                data.get("birthday_start"),
                data.get("birthday_end")
        );

        response =
                new PersonController()
                        .getPersons(request);

        personResponse =
                response.as(PersonResponse.class);
    }

    @Then("Total data should be {int}")
    public void verifyTotal(int expectedTotal) {

        PersonAssertions.verifyTotal(
                personResponse,
                expectedTotal);
    }

    @Then("All genders should be {string}")
    public void verifyGender(String gender) {

        PersonAssertions.verifyGender(
                personResponse,
                gender);
    }


    @Then("All birthdays should be between {string} and {string}")
    public void verifyBirthday(
            String startDate,
            String endDate) {

        PersonAssertions.verifyBirthdayRange(
                personResponse,
                startDate,
                endDate);
    }

}