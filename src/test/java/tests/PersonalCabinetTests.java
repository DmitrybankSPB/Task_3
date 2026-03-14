package tests;

import api.CreateUserApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.*;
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
    private MainPageAfterLogin objMainPageAfterLogin;
    private PersonalCabinetPage objPersonalCabinetPage;
    private LoginPage objLoginPage;

    @BeforeEach
    public void createUserAndLogin(){
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        MainPage objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.clickPersonalCabinetButon();

        objPersonalCabinetPage = new PersonalCabinetPage(driver);
        objPersonalCabinetPage.waitPersonalCabinetLoad();
    }

    @Test
    @DisplayName("Переход по клику на личный кабинет")
    public void navigateToPersonalCabinet(){

        Assertions.assertEquals("В этом разделе вы можете изменить свои персональные данные",
                objPersonalCabinetPage.getPersonalInfoText(),
                "Текст информационного сообщения неверный");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    public void navigateFromPersonalCabinetToConstructor(){
        objPersonalCabinetPage.clickConstructorButton();

        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.isCollectBurgerDisplayed();

        Assertions.assertEquals("Соберите бургер",
                objMainPageAfterLogin.getCollectBurgerText(),
                "Неверное сообщение на главной странице");
    }

    @Test
    @DisplayName("Переход по клику на логотип Stellar Burger из личного кабинета")
    public void navigateFromPersonlCabinetToLogo(){
        objPersonalCabinetPage.clickStellarBurgerLogo();

        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
        objMainPageAfterLogin.isCollectBurgerDisplayed();

        Assertions.assertEquals("Соберите бургер",
                objMainPageAfterLogin.getCollectBurgerText(),
                "Неверное сообщение на главной странице");
    }

    @Test
    @DisplayName("Проверяем выход из личного кабинета по кнопке 'Выйти'")
    public void logOutFromPersonalCabinet(){
        objPersonalCabinetPage.clickLogOutButton();
        objLoginPage.waitForLoginPage();

        Assertions.assertTrue(objLoginPage.isEnterButtonDisplayed(),
                "После выхода должна отображаться кнопка Войти");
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
