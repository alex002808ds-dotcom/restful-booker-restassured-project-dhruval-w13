package com.restful.booker.automation.cucumber.steps;

import com.restful.booker.automation.utils.TestUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;

public class BookingSteps {

    static String firstname = null;
    static String lastname = null;
    static String additionalneeds = null;
    static int bookingID;

    @Steps
    com.restful.booker.automation.bookingifo.BookingSteps steps;

    @Given("Booking application is running")
    public void bookingApplicationIsRunning() {

    }

    @When("I create a new booking by providing the information firstname {string} lastname {string} totalprice {string} checkin {string} checkout {string} depositpaid {string} additionalneeds {string}")
    public void iCreateANewBookingByProvidingTheInformationFirstnameLastnameTotalpriceCheckinCheckoutDepositpaidAdditionalneeds(String _firstname, String _lastname, String _totalPrice, String arg3, String arg4, String _depositpaid, String _additionalneeds) {
        boolean depositpaid = Boolean.parseBoolean(_depositpaid);
        int totalprice = Integer.parseInt(_totalPrice);
        firstname = TestUtils.getRandomValue() + _firstname;
        lastname = TestUtils.getRandomValue() + _lastname;
        ValidatableResponse response = steps.createBooking(firstname, lastname, totalprice, depositpaid, _additionalneeds);
        response.log().all().statusCode(200);
    }

    @Then("I verify that the booking with firstname {string} is created")
    public void iVerifyThatTheBookingWithFirstnameIsCreated(String arg0) {
        Response response = steps.getBookingByFirstName(firstname);
        bookingID = response.jsonPath().getInt("[0].bookingid");
    }

    @Then("The booking with firstname {string} is update successfully")
    public void theBookingWithFirstnameIsUpdateSuccessfully(String arg0) {

    }

    @And("I update the booking with information firstname {string} lastname {string} totalprice {string} checkin {string} checkout {string} depositpaid {string} additionalneeds {string}")
    public void iUpdateTheBookingWithInformationFirstnameLastnameTotalpriceCheckinCheckoutDepositpaidAdditionalneeds(String _firstname, String _lastname, String _totalPrice, String arg3, String arg4, String _depositpaid, String _additionalneeds) {
        boolean depositpaid = Boolean.parseBoolean(_depositpaid);
        int totalprice = Integer.parseInt(_totalPrice);
        firstname = "Update" + firstname;
        steps.updateBooking(bookingID, firstname, lastname, totalprice, depositpaid, _additionalneeds);
        Response response = steps.getBookingByFirstName(firstname);
        bookingID = response.jsonPath().getInt("[0].bookingid");
    }

    @And("I delete the booking that created with firastname {string}")
    public void iDeleteTheBookingThatCreatedWithFirastname(String arg0) {
        steps.deleteBooking(bookingID).statusCode(204);
        Response response = steps.getBookingByID(bookingID);
        response.then().log().all().statusCode(404);
    }

    @Then("The booking deleted successfull from the application")
    public void theBookingDeletedSuccessfullFromTheApplication() {

    }


}
