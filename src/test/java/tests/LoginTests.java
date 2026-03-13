package tests;

import api.CreateUserApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.*;

import java.util.UUID;

public class LoginTests extends BaseTest {

    private String accessToken;
    private CreateUserApi createUserApi = new CreateUserApi();
    private LoginUserApi loginUserApi = new LoginUserApi();
    private CreateUser createUser;
    private LoginUser loginUser;

    @Test
    @DisplayName("Вход по кнопке Войти в аккаунт на главной")
    public void loginWithEnterToAccount() {

        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.fillEmail(createUser.getEmail());
        objLoginPage.fillPassword(createUser.getPassword());
        objLoginPage.clickEnterButton();

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed());
    }

   @Test
    @DisplayName("Вход через кнопку Личный кабинет")
    public void logWithPersonalAccountButton() {
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickPersonalCabinet();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.fillEmail(createUser.getEmail());
        objLoginPage.fillPassword(createUser.getPassword());
        objLoginPage.clickEnterButton();

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void logWithButtonInRegisterForm() {
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickPersonalCabinet();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.clickRegistration();

        RegisterPage objRegisterPage = new RegisterPage(driver);
        objRegisterPage.waitRegisterPage();
        objRegisterPage.clickEnterLink();

        objLoginPage.waitForLoginPage();
        objLoginPage.fillEmail(createUser.getEmail());
        objLoginPage.fillPassword(createUser.getPassword());
        objLoginPage.clickEnterButton();

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void logWithRecoveryFormEnterButton(){
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickPersonalCabinet();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.clickRecoverPassword();

        RecoveryPage objRecoveryPage = new RecoveryPage(driver);
        objRecoveryPage.waitRecoveryForm();
        objRecoveryPage.clickEnterRecoveryButton();

        objLoginPage.waitForLoginPage();
        objLoginPage.fillEmail(createUser.getEmail());
        objLoginPage.fillPassword(createUser.getPassword());
        objLoginPage.clickEnterButton();

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed());
    }

    @AfterEach
    public void deleteUser() {
        if (loginUser != null) {
            Response response = loginUserApi.loginUser(loginUser);
            accessToken = loginUserApi.getAccessToken(response);
            createUserApi.deleteUser(accessToken);
        }

    }


}
