package api;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CreateUser;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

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

    @Step ("Проверка создания пользователя (success: true) и статус код (200)")
    public void checkSuccessTrueAndCorrectStatusCode(Response response){
        response.then().assertThat().body("success", equalTo(true))
                .and().statusCode(200);
    }

    @Step ("Получение accessToken пользователя")
    public String getAccessTokenOfUser(Response response){
        String accessToken = response.then().statusCode(200)
                .extract().body().path("accessToken");
        return accessToken;
    }

    @Step ("Удаление пользователя по accessToken")
    public Response deleteUser(String accessToken){
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(DELETE_USER);
    }
}