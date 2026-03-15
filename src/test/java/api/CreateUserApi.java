package api;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CreateUser;

import static io.restassured.RestAssured.given;

public class CreateUserApi {

    private final String CREATE_USER_PATH = "/api/auth/register";
    private final String DELETE_USER = "/api/auth/user";

    @Step ("Создание пользователя")
    public Response createUser (CreateUser createUser){
        Allure.parameter("email", createUser.getEmail());

        Response response = given()
                .contentType(ContentType.JSON)
                .body(createUser)
                .when()
                .post(CREATE_USER_PATH);
        return response;
    }

    @Step ("Удаление пользователя по accessToken")
    public Response deleteUser(String accessToken){
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(DELETE_USER);
    }
}