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

import java.util.UUID;

public class ConstructorTests extends BaseTest {

    private String accessToken;
    private CreateUserApi createUserApi = new CreateUserApi();
    private LoginUserApi loginUserApi = new LoginUserApi();
    private CreateUser createUser;
    private LoginUser loginUser;
    private MainPage objMainPage;
    private LoginPage objLoginPage;
    private MainPageAfterLogin objMainPageAfterLogin;


    @BeforeEach
    public void createUserAndOpenMainPage() {
        createUser = new CreateUser("user" + UUID.randomUUID() + "@mail.ru", "Password123", "Ivan");
        createUserApi.createUser(createUser);
        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());

        objMainPage = new MainPage(driver);
        objMainPage.openMainPage();
        objMainPage.waitMainPageLoad();
        objMainPage.clickLogInToAccount();

        objLoginPage = new LoginPage(driver);
        objLoginPage.waitForLoginPage();
        objLoginPage.loginWithEmailAndPassword(createUser.getEmail(), createUser.getPassword());

        objMainPageAfterLogin = new MainPageAfterLogin(driver);
        objMainPageAfterLogin.waitMainPageAfterLoginLoad();
    }

    @Test
    @DisplayName("Проверка перехода по вкладке Булки")
    public void navigateBunsTab() {
        objMainPageAfterLogin.waitBunsLoad();
        Assertions.assertTrue(objMainPageAfterLogin.isBunsTabActive(),
                "Вкладка 'Булки' должна быть активна по умолчанию");
    }

    @Test
    @DisplayName("Проверка перехода по вкладке Соусы")
    public void navigateSaucesTab(){
        objMainPageAfterLogin.clickSauces();
        Assertions.assertTrue(objMainPageAfterLogin.isSaucesTabActive(),
                "Вкладка Соусы должна быть активной");
    }

    @Test
    @DisplayName("Проверка перехода по вкладке Начинки")
    public void navigateFillingsTab(){
        objMainPageAfterLogin.clickFillings();
        Assertions.assertTrue(objMainPageAfterLogin.isFillingsTabActive(),
                "Вкладка Начинки должна быть активной");
    }

    @Test
    @DisplayName("Переход на вкладку Булки с вкладки Соусы")
    public void navigateToBunsFromSauces(){
        objMainPageAfterLogin.clickSauces();
        objMainPageAfterLogin.clickBuns();
        objMainPageAfterLogin.waitBunsLoad();
        Assertions.assertTrue(objMainPageAfterLogin.isBunsTabActive(),
                "Вкладка Булки должна быть активной");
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

