package tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import utils.WebDriverFactory;

import static io.restassured.RestAssured.given;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "https://stellarburgers.education-services.ru";
        RestAssured.requestSpecification = given()
                .baseUri(RestAssured.baseURI)
                .header("Content-type", "application/json");
        driver = WebDriverFactory.createDriver();
    }

    @AfterEach
    void tearDown(){
        if (driver!=null){
            driver.quit();
        }
    }
}
