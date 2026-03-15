package tests;

import api.CreateUserApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.*;
import pageobject.*;

import java.util.UUID;

public class LoginTests extends BaseTest {

    private String accessToken;
    private CreateUserApi createUserApi = new CreateUserApi();
    private LoginUserApi loginUserApi = new LoginUserApi();
    private CreateUser createUser;
    private LoginUser loginUser;
    private MainPage objMainPage;
    private LoginPage objLoginPage;
    private MainPageAfterLogin objMainPageAfterLogin;


    @BeforeEach
    public void createUserAndOpenMainPage(){
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
    }

    @Test
    @DisplayName("Вход по кнопке Войти в аккаунт на главной")
    public void loginWithEnterToAccount() {
        objMainPage.clickLogInToAccount();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается после логина");
    }

   @Test
    @DisplayName("Вход через кнопку Личный кабинет")
    public void logWithPersonalAccountButton() {
        objMainPage.clickPersonalCabinet();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается после логина");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void logWithButtonInRegisterForm() {
        objMainPage.clickPersonalCabinet();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.clickRegistration();

        RegisterPage objRegisterPage = new RegisterPage(driver);
        objRegisterPage.waitRegisterPage();
        objRegisterPage.clickEnterLink();

        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается после логина");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void logWithRecoveryFormEnterButton(){
        objMainPage.clickPersonalCabinet();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.clickRecoverPassword();

        RecoveryPage objRecoveryPage = new RecoveryPage(driver);
        objRecoveryPage.waitRecoveryForm();
        objRecoveryPage.clickEnterRecoveryButton();

        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();

        Assertions.assertTrue(objMainPageAfterLogin.isMakeOrderButtonDisplayed(),
                "Кнопка 'Оформить заказ' не отображается после логина");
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
