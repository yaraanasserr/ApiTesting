package com.qa.todo.testcases;
import com.qa.todo.apis.UserApi;
import com.qa.todo.data.Error;
import com.qa.todo.models.ErrorPojo;
import com.qa.todo.models.UserPojo;
import com.qa.todo.steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

@Feature("User Feature")
public class UserTest {

    @Story("user Can Register")
    @Test(description = "user Can Register")
    public void userCanRegister(){
        UserPojo user = UserSteps.generateUser(); // user generation
        Response response = UserApi.register(user); //user is being registered
        UserPojo returnedUser = response.body().as(UserPojo.class); //deserializtion
        assertThat(response.statusCode(),equalTo(201));
        assertThat(returnedUser.getFirstName(),equalTo(user.getFirstName()));
    }

    @Story("should Not Be Able To Register With Same Emial")
    @Test(description = "should Not Be Able To Register With Same Emial")
    public void shouldNotBeAbleToRegisterWithSameEmial(){
        UserPojo user = UserSteps.getRegisteredUser(); //generating and registering a new user
        Response response = UserApi.register(user); //trying to register again with same user
        ErrorPojo returnedError = response.body().as(ErrorPojo.class); //deserializing the error returned from the response
        assertThat(response.statusCode(),equalTo(400));
        assertThat(returnedError.getMessage(),equalTo(Error.EMAIL_IS_ALREADY_REGISTERED));
    }

    @Story("should Be Able To Login")
    @Test(description = "should Be Able To Login")
    public void shouldBeAbleToLogin(){

        UserPojo user = UserSteps.getRegisteredUser();
        UserPojo loginData = new UserPojo(user.getEmail() , user.getPassword()); //serialization instead of hardcoding the user we used user's constructor
        Response response = UserApi.login(loginData); //logging in with the registered user
        UserPojo returnedUser = response.body().as(UserPojo.class); //deserialization to compare with the request

        assertThat(response.statusCode(),equalTo(200));
        assertThat(returnedUser.getFirstName() , equalTo (user.getFirstName()));
        assertThat(returnedUser.getAccessToken() , not(equalTo(null)));
    }

    @Story("should Not Be Able To Join With Invalid Email And Password")
    @Test (description = "should Not Be Able To Join With Invalid Email And Password")
    public void shouldNotBeAbleToJoinWithInvalidEmailAndPassword() {

        UserPojo user = UserSteps.getRegisteredUser(); //registering a new user
        UserPojo loginData = new UserPojo(user.getEmail() , "wrongpassword"); //entreing with wrong data
        Response response = UserApi.login(loginData); //logging in this wrong data
        ErrorPojo returnedError = response.body().as(ErrorPojo.class); //deserialization to compare

        assertThat(response.statusCode(),equalTo(401));
        assertThat(returnedError.getMessage() , equalTo(Error.EMAIL_OR_PASSWORD_IS_WRONG));

    }


}
