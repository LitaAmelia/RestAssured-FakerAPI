package model;

public class PersonRequest {

    private String quantity;
    private String gender;
    private String birthdayStart;
    private String birthdayEnd;

    public PersonRequest(
            String quantity,
            String gender,
            String birthdayStart,
            String birthdayEnd) {

        this.quantity = quantity;
        this.gender = gender;
        this.birthdayStart = birthdayStart;
        this.birthdayEnd = birthdayEnd;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getGender() {
        return gender;
    }

    public String getBirthdayStart() {
        return birthdayStart;
    }

    public String getBirthdayEnd() {
        return birthdayEnd;
    }
}