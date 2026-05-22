package controller;

import config.ConfigManager;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseController {

    protected RequestSpecification request() {

        return given()
                .baseUri(ConfigManager.getBaseUrl());
    }
}