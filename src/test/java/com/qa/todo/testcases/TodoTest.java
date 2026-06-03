package com.qa.todo.testcases;
import com.qa.todo.apis.TodoApi;
import com.qa.todo.data.Error;
import com.qa.todo.models.ErrorPojo;
import com.qa.todo.models.TodoPojo;
import com.qa.todo.models.UserPojo;
import com.qa.todo.steps.TodoSteps;
import com.qa.todo.steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

@Feature("Todo Feature")
public class TodoTest {

    @Story("should Be Able To Add Todo")
    @Test(description = "should Be Able To Add Todo")
    public void shouldBeAbleToAddTodo() {

        String token = UserSteps.getUserToken();
        TodoPojo todo = TodoSteps.generateTodo();
        Response response = TodoApi.addTodo(todo , token);
        TodoPojo returnedtodo = response.body().as(TodoPojo.class);
        assertThat(response.statusCode(),equalTo(201));
        assertThat(returnedtodo.getIsCompleted() , equalTo(todo.getIsCompleted()));
        assertThat(returnedtodo.getItem() , equalTo(todo.getItem()));
    }

    @Story("should Not Be Able Todo Without Is completed")
    @Test(description = "should Not Be Able Todo Without Is completed")
    public void shouldNotBeAbleTodoWithoutIscompleted(){

        String token = UserSteps.getUserToken();
        TodoPojo todo = new TodoPojo( "Learn Appium" );
        Response response = TodoApi.addTodo(todo , token);
        ErrorPojo returnedError = response.body().as(ErrorPojo.class);

        assertThat(response.statusCode(),equalTo(400));
        assertThat(returnedError.getMessage() , equalTo(Error.IS_COMPLETED_IS_REQUIRED));
    }

    @Story("should Be Able To Get A Todo By Id")
    @Test (description = "should Be Able To Get A Todo By Id")
    public void shouldBeAbleToGetATodoById() {

        String token = UserSteps.getUserToken();
        TodoPojo todo = TodoSteps.generateTodo();
        String TaskId = TodoSteps.getTodoId( todo ,token);
        Response response = TodoApi.getTodo(TaskId , token);
        TodoPojo returnedtodo = response.body().as(TodoPojo.class);

        assertThat(response.statusCode(),equalTo(200));
        assertThat(returnedtodo.getIsCompleted() , equalTo(false));
        assertThat(returnedtodo.getItem() , equalTo(todo.getItem()));

    }

    @Story("should Be Able To Delete A Todo By Id")
    @Test  (description = "should Be Able To Delete A Todo By Id")
    public void shouldBeAbleToDeleteATodoById() {

        String token = UserSteps.getUserToken();
        TodoPojo todo = TodoSteps.generateTodo();
        String TaskId = TodoSteps.getTodoId( todo ,token);
        Response response = TodoApi.deleteTodo(TaskId ,token) ;
        TodoPojo returnedtodo = response.body().as(TodoPojo.class);

        assertThat(response.statusCode(),equalTo(200));
        assertThat(returnedtodo.getIsCompleted() , equalTo(false));
        assertThat(returnedtodo.getItem() , equalTo(todo.getItem()));

    }

}
