package controller;

import io.restassured.response.Response;
import model.PersonRequest;

public class PersonController extends BaseController {

    public Response getPersons(PersonRequest request) {

        return request()
                .queryParam("_quantity", request.getQuantity())
                .queryParam("_gender", request.getGender())
                .queryParam("_birthday_start", request.getBirthdayStart())
                .queryParam("_birthday_end", request.getBirthdayEnd())
                .when()
                .get("/api/v2/persons");
    }
}