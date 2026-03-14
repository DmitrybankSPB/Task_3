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
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.MainPageAfterLogin;
import pageobject.PersonalCabinetPage;

import java.util.UUID;

public class PersonalCabinetTests extends BaseTest {

    private String accessToken;
    private CreateUser createUser;
    private LoginUser loginUser;
    private CreateUserApi createUserApi = new CreateUserApi();
    private LoginUserApi loginUserApi = new LoginUserApi();

    @Test
    @DisplayName("Переход по клику на личный кабинет")
    public void navigateToPersonalCabinet(){

        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.clickPersonalCabinetButon();

        PersonalCabinetPage objPersonalCabinetPage = new PersonalCabinetPage(driver);
        objPersonalCabinetPage.waitPersonalCabinetLoad();

        Assertions.assertEquals("В этом разделе вы можете изменить свои персональные данные", objPersonalCabinetPage.getPersonalInfoText(), "Текст информационного сообщения неверный");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    public void navigateFromPersonalCabinetToConstructor(){
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.clickPersonalCabinetButon();

        PersonalCabinetPage objPersonalCabinetPage = new PersonalCabinetPage(driver);
        objPersonalCabinetPage.waitPersonalCabinetLoad();
        objPersonalCabinetPage.clickConstructorButton();

        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.isCollectBurgerDisplayed();

        Assertions.assertEquals("Соберите бургер", objMainPageAfterLogin.getCollectBurgerText(), "Неверное сообщение на главной странице");
    }

    @Test
    @DisplayName("Переход по клику на логотип Stellar Burger из личного кабинета")
    public void navigateFromPersonlCabinetToLogo(){
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.clickPersonalCabinetButon();

        PersonalCabinetPage objPersonalCabinetPage = new PersonalCabinetPage(driver);
        objPersonalCabinetPage.waitPersonalCabinetLoad();
        objPersonalCabinetPage.clickStellarBurgerLogo();

        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.isCollectBurgerDisplayed();

        Assertions.assertEquals("Соберите бургер", objMainPageAfterLogin.getCollectBurgerText(), "Неверное сообщение на главной странице");
    }

    @Test
    @DisplayName("Проверяем выход из личного кабинета по кнопке 'Выйти'")
    public void logOutFromPersonalCabinet(){

        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        LoginPage objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        MainPageAfterLogin objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.clickPersonalCabinetButon();

        PersonalCabinetPage objPersonalCabinetPage = new PersonalCabinetPage(driver);
        objPersonalCabinetPage.waitPersonalCabinetLoad();
        objPersonalCabinetPage.clickLogOutButton();

        objLoginPage.waitForLoginPage();

        Assertions.assertTrue(objLoginPage.isEnterButtonDisplayed(),"После выхода должна отображаться кнопка Войти");
    }


    @AfterEach
    void deleteUser(){
        if (loginUser != null) {
            Response response = loginUserApi.loginUser(loginUser);
            accessToken = loginUserApi.getAccessToken(response);
            createUserApi.deleteUser(accessToken);
        }
    }

}
