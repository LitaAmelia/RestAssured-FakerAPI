package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonResponse {

    private int total;
    private List<Person> data;

    public int getTotal() {
        return total;
    }

    public List<Person> getData() {
        return data;
    }
}