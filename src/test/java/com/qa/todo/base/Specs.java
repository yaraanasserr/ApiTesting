package com.qa.todo.base;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class Specs {

    public static String getEnv() {
        String env = System.getProperty("env", "Production");
        String baseUrl ;

        switch (env) {
            case "Production" :
                baseUrl = "https://todo.qacart.com";
                break ;
            case "Local" :
                baseUrl = "httb://localhost:3000" ;
            default:
                throw new RuntimeException("This Enviroment is not supported");
        }
        return baseUrl ;

    }

    public static RequestSpecification getRequestSpec() {
        return given()
                .baseUri(getEnv())
                .contentType(ContentType.JSON)
                .log().all();
    }
}
