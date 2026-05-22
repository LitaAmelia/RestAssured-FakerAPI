package utils;

import config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.qameta.allure.restassured.AllureRestAssured;

public class ApiClient {

    static {
        RestAssured.baseURI = ConfigManager.getBaseUrl();
        System.out.println("BASE URL = " + ConfigManager.getBaseUrl());
    }

    public static Response get(String endpoint) {
        return RestAssured
                .given()
                .filter(new AllureRestAssured())
                .when()
                .get(endpoint);
    }
}