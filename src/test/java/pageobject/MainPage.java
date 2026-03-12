package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //URL страницы
    private final String MAIN_URL = "https://stellarburgers.education-services.ru/";
    //кнопка "Личный кабинет"
    private final By PERSONAL_CABINET = By.xpath(".//p[contains (text(), 'Личный Кабинет')]");
    //кнопка "Войти в аккаунт" на главной
    private final By LOG_IN_TO_ACCOUNT = By.xpath(".//button[text() = 'Войти в аккаунт']");
    //Кнопка "Конструктор"
    private final By CONSTRUCTOR = By.xpath(".//p[text()='Конструктор']");
    //Логотип STELLAR BURGERS
    private final By STELLAR_BURGERS = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']/a");
    //кнопка "Булки"
    private final By BUNS = By.xpath(".//span[text()='Булки']");
    //кнопка "Соусы"
    private final By SAUCES = By.xpath(".//span[text()='Соусы']");
    //кнопка "Начинки"
    private final By FILLINGS = By.xpath(".//span[text()='Начинки']");

    public MainPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step ("Переходим на главную страницу")
    public void openMainPage(){
        driver.get(MAIN_URL);
    }

    @Step ("Нажимаем на Войти в аккаунт")
    public void clickLogInToAccount(){
        driver.findElement(LOG_IN_TO_ACCOUNT).click();
    }

    @Step ("Нажимаем на Личный Кабинет")
    public void clickPersonalCabinet(){
        driver.findElement(PERSONAL_CABINET).click();
    }

    @Step ("Нажимаем на Конструктор")
    public void clickConstructor(){
        driver.findElement(CONSTRUCTOR).click();
    }

    @Step ("Выбираем раздел булки")
    public void clickBuns() {
        driver.findElement(BUNS).click();
    }

    @Step ("Выбираем раздел Соусы")
    public void clickSauces() {
        driver.findElement(SAUCES).click();
    }

    @Step ("Выбираем раздел Начинки")
    public void clickFillings(){
        driver.findElement(FILLINGS).click();
    }

    @Step ("Нажимаем на иконку STELLAR BURGERS")
    public void clickStellarBurges(){
        driver.findElement(STELLAR_BURGERS).click();
    }

    @Step ("Ожидаем загрузки Главной страницы")
    public void waitMainPageLoad(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(PERSONAL_CABINET));
    }
}
