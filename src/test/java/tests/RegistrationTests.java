package tests;

import api.CreateUserApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.*;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.RegisterPage;

import java.util.UUID;


public class RegistrationTests extends BaseTest{

    private String accessToken;
    private CreateUser createUser;
    private LoginUser loginUser;
    private RegisterPage objRegisterPage;
    private LoginPage objLoginPage;

    @BeforeEach
    public void navigateToRegisterPage(){
        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickPersonalCabinet();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.clickRegistration();

        objRegisterPage = new RegisterPage(driver);
        objRegisterPage.waitRegisterPage();
    }

    @Test
    @DisplayName("Проверка регистрации нового пользователя")
    public void registration(){

        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru",
                "Password123", "Ivan");

        objRegisterPage.registerNewUser(createUser.getName(), createUser.getEmail(), createUser.getPassword());
        objLoginPage.waitForLoginPage();

        Assertions.assertTrue(objLoginPage.isEnterButtonDisplayed(), "Кнопка 'Войти' не отображается после регистрации");
    }


    @Test
    @DisplayName("Проверяем ошибку короткого пароля")
    public void tooShortPasswordRegistration(){
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru",
                "qwe1", "Ivan");

        objRegisterPage.registerNewUser(createUser.getName(), createUser.getEmail(), createUser.getPassword());
        objRegisterPage.waitWrongPasswordMistake();

        Assertions.assertEquals("Некорректный пароль", objRegisterPage.getTooShortPasswordText(), "Аллерт о некорректном пароле не появился");
    }

    @AfterEach
    void deleteUser(){
        if (createUser!=null) {


                LoginUserApi loginUserApi = new LoginUserApi();
                loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());
                Response response = loginUserApi.loginUser(loginUser);

                if(response.statusCode() == 200){
                    accessToken = loginUserApi.getAccessToken(response);
                    CreateUserApi createUserApi = new CreateUserApi();
                    createUserApi.deleteUser(accessToken);
                }
            }
        }
}


