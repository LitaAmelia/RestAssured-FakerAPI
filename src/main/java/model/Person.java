package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Person {

    private String gender;
    private String birthday;

    public String getGender() {
        return gender;
    }

    public String getBirthday() {
        return birthday;
    }
}