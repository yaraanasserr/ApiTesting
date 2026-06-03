package com.qa.todo.apis;

import com.qa.todo.base.Specs;
import com.qa.todo.data.Route;
import com.qa.todo.models.TodoPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TodoApi {

    public static Response addTodo(TodoPojo todo , String token) {
        return given()
                .baseUri("https://todo.qacart.com")
                .contentType(ContentType.JSON)
                .auth().oauth2(token)
                .body(todo)
                .when()
                .post(Route.TODOS_ROUTE)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response getTodo (String TaskId , String token ) {
        return given()
                .spec(Specs.getRequestSpec())
                .auth().oauth2(token)
                .when()
                .get(Route.TODOS_ROUTE + "/" + TaskId)
                .then()
                .extract().response();
    }

    public static Response deleteTodo(String TaskId , String token) {
        return given()
                .spec(Specs.getRequestSpec())
                .auth().oauth2(token)
                .when()
                .delete( Route.TODOS_ROUTE + "/" + TaskId)
                .then()
                .log().all()
                .extract().response();
    }
}
