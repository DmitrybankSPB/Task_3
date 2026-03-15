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

    @Step ("Ожидаем загрузки Главной страницы")
    public void waitMainPageLoad(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(PERSONAL_CABINET));
    }

}
