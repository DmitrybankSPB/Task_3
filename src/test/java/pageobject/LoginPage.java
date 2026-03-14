package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //поле ввода "Email"
    private final By EMAIL = By.xpath(".//label[text()='Email']/following-sibling::input");
    //поле ввода "Пароль"
    private final By PASSWORD = By.name("Пароль");
    //кнопка "Войти" на странице входа
    private final By ENTER_BUTTON = By.xpath(".//button[text()='Войти']");
    //ссылка "Зарегистрироваться"
    private final  By REGISTRATION = By.xpath(".//a[contains(text(), 'Зарегистрироваться')]");
    //кнопка "Восстановить пароль"
    private final By RECOVER_PASSWORD = By.xpath(".//a[text()='Восстановить пароль']");

    public LoginPage (WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step ("Заполняем поле Email")
    public void fillEmail (String email){
        driver.findElement(EMAIL).sendKeys(email);
    }

    @Step ("Заполняем поле Пароль")
    public void fillPassword (String password){
        driver.findElement(PASSWORD).sendKeys(password);
    }

    @Step ("Нажимаем на кнопку Войти")
    public void clickEnterButton() {
        driver.findElement(ENTER_BUTTON).click();
    }

    @Step ("Логинимся с email и паролем")
    public void loginWithEmailAndPassword(String email, String password){
        fillEmail(email);
        fillPassword(password);
        clickEnterButton();
    }

    @Step ("Нажимаем на ссылку Зарегистрироваться")
    public void clickRegistration() {
        driver.findElement(REGISTRATION).click();
    }

    @Step ("Нажимаем на ссылку Восстановить пароль")
    public void clickRecoverPassword(){
        driver.findElement(RECOVER_PASSWORD).click();
    }

    @Step ("Получаем URL страницы логина")
    public String getLoginPageUrl(){
        return driver.getCurrentUrl();
    }

    @Step ("Проверяем, что кнопка Войти отображается")
    public boolean isEnterButtonDisplayed(){
        return driver.findElement(ENTER_BUTTON).isDisplayed();
    }

    @Step ("Ожидаем загрузку страницы логина")
    public void waitForLoginPage(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(ENTER_BUTTON));
    }
}
