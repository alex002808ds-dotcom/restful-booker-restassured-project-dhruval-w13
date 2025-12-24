package com.restful.booker.automation.testbase;

import com.restful.booker.automation.constants.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

/**
 * Created by Jay
 */
public class TestBase {

    @BeforeClass
    public static void setUp() {
        RestAssured.baseURI="https://restful-booker.herokuapp.com";
        RestAssured.basePath= Path.BOOKING;
    }
}