package view;

import model.Person;
import model.PersonResponse;
import org.testng.Assert;

import java.time.LocalDate;

public class PersonAssertions {

    public static void verifyTotal(
            PersonResponse response,
            int expectedTotal) {

        Assert.assertEquals(
                response.getTotal(),
                expectedTotal,
                "Total mismatch");
    }

    public static void verifyGender(
            PersonResponse response,
            String expectedGender) {

        for (Person person : response.getData()) {

            Assert.assertEquals(
                    person.getGender(),
                    expectedGender,
                    "Gender mismatch");
        }
    }

    public static void verifyBirthdayRange(
            PersonResponse response,
            String startDate,
            String endDate) {

        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        for (Person person : response.getData()) {

            LocalDate birthday =
                    LocalDate.parse(person.getBirthday());

            Assert.assertTrue(
                    !birthday.isBefore(start)
                            && !birthday.isAfter(end),
                    String.format(
                            "Birthday %s not between %s and %s",
                            birthday,
                            startDate,
                            endDate));
        }
    }
}