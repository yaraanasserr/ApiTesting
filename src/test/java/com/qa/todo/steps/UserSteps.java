package com.qa.todo.steps;

import com.github.javafaker.Faker;
import com.qa.todo.apis.UserApi;
import com.qa.todo.models.UserPojo;
import io.restassured.response.Response;

public class UserSteps {

    public static UserPojo generateUser () {
        Faker faker = new Faker() ;
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();
        String password = "123456789" ;
        UserPojo user = new UserPojo( firstName ,lastName , email , password );
        return user ;
    }

    public static UserPojo getRegisteredUser () {
        UserPojo user = generateUser();
        UserApi.register(user);
        return user;
    }

    public static String getUserToken() {
        UserPojo user = generateUser();
        Response response = UserApi.register(user) ;
        return response.body().path("access_token");
    }




}
