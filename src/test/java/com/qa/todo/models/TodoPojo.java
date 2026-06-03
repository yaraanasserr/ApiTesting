package com.qa.todo.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.qa.todo.testcases.TodoTest;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TodoPojo {

    @JsonProperty("isCompleted")
    private Boolean isCompleted ;

    @JsonProperty("_id")
    private String id ;

    private String item;
    private String userID;
    private String createdAt;

    @JsonProperty("__v")
    private String v;

    public TodoPojo() {
    }

    public TodoPojo(String item) {
        this.item = item ;
    }

    public TodoPojo(Boolean isCompleted, String item) {
        this.isCompleted = isCompleted;
        this.item = item;
    }


    @JsonProperty("isCompleted")
    public void setIsCompleted(Boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    @JsonProperty("_id")
    public void setId(String id) {
        this.id = id;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @JsonProperty("__v")
    public void setV(String v) {
        this.v = v;
    }

    @JsonProperty("isCompleted")
    public Boolean getIsCompleted() {
        return isCompleted;
    }

    @JsonProperty("_id")
    public String getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public String getUserID() {
        return userID;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    @JsonProperty("__v")
    public String getV() {
        return v;
    }





}
