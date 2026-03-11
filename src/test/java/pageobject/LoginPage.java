package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    public WebDriver driver;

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

    @Step ("Нажимаем на ссылку Зарегистрироваться")
    public void clickRegistration() {
        driver.findElement(REGISTRATION).click();
    }

    @Step ("Нажимаем на ссылку Восстановить пароль")
    public void clickRecoverPassword(){
        driver.findElement(RECOVER_PASSWORD).click();
    }
}
