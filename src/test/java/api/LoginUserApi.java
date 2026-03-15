package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.LoginUser;


import static io.restassured.RestAssured.given;

public class LoginUserApi {

    private final String LOGIN_PATH = "api/auth/login";

    @Step("Логин пользователя с email: {loginUser.email}")
    public Response loginUser(LoginUser loginUser){

        Response response = given()
                .contentType(ContentType.JSON)
                .body(loginUser)
                .when()
                .post(LOGIN_PATH);
        return response;
    }

    @Step ("Извлекаем accessToken")
    public String getAccessToken(Response response){
        String accessToken = response.then().assertThat().statusCode(200)
                .extract().body().path("accessToken");
        return accessToken;
    }
}
