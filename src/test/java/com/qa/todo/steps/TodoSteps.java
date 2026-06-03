package com.qa.todo.steps;

import com.github.javafaker.Faker;
import com.qa.todo.apis.TodoApi;
import com.qa.todo.models.TodoPojo;
import io.restassured.response.Response;

public class TodoSteps {

    public static TodoPojo generateTodo () {
        Faker faker = new Faker() ;
        String item = faker.book().title();
        boolean isCompleted = false;

        return new TodoPojo(false , item ) ;
    }

    public static String getTodoId( TodoPojo todo , String token) {
        Response response = TodoApi.addTodo(todo , token);
        return response.body().path("_id");

    }


}
