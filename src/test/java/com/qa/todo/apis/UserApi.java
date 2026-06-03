package com.qa.todo.apis;

import com.qa.todo.base.Specs;
import com.qa.todo.data.Route;
import com.qa.todo.models.UserPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    public static Response register(UserPojo user){
        return given()
                .spec(Specs.getRequestSpec())
                .body(user)
                .when()
                .post(Route.REGISTER_ROUTE)
                .then()
                .extract().response();
    }

    public static Response login ( UserPojo user) {
        return given()
                .spec(Specs.getRequestSpec())
                .body(user)
                .when()
                .post(Route.LOGIN_ROUTE)
                .then()
                .extract().response();

    }



}
