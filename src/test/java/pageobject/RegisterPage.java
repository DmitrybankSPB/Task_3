package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //поле ввода "Имя"
    private final By NAME = By.xpath(".//label[text()='Имя']/following-sibling::input");
    //поле ввода "Email"
    private final By EMAIL = By.xpath(".//label[text()='Email']/following-sibling::input");
    //поле ввода "Пароль"
    private final By PASSWORD = By.name("Пароль");
    //Кнопка "Зарегистрироваться"
    private final By REGISTRATION_BUTTON = By.xpath(".//button[text() = 'Зарегистрироваться']");
    //ошибка пароля
    private final By WRONG_PASSWORD = By.xpath(".//p[text() = 'Некорректный пароль']");
    //кнопка "Войти" в форме регистрации
    private final By ENTER_REGISTRATION = By.xpath(".//p[text()='Уже зарегистрированы?']/a");

    public RegisterPage (WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step("Заполняем поле Имя")
    public void fillName (String name){
        driver.findElement(NAME).sendKeys(name);
    }

    @Step("Заполняем поле Email")
    public void fillEmail (String email){
        driver.findElement(EMAIL).sendKeys(email);
    }

    @Step ("Заполняем поле Пароль")
    public void fillPassword (String password){
        driver.findElement(PASSWORD).sendKeys(password);
    }

    @Step ("Нажимаем на кнопку Зарегистрироваться")
    public void clickRegisterButton(){
        driver.findElement(REGISTRATION_BUTTON).click();
    }

    @Step("Регистрируем нового пользователя")
    public void registerNewUser(String name, String email, String password){
        fillName(name);
        fillEmail(email);
        fillPassword(password);
        clickRegisterButton();
    }

    @Step ("Ожидаем загрузку страницы регистрации")
    public void waitRegisterPage(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(REGISTRATION_BUTTON));
    }

    @Step ("Ждем появления ошибки Некорректный пароль")
    public void waitWrongPasswordMistake(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(WRONG_PASSWORD));
    }

    @Step ("Получаем текст ошибки короткого пароля")
    public String getTooShortPasswordText(){
        return driver.findElement(WRONG_PASSWORD).getText();
    }

    @Step ("Нажимаем на ссылку Войти")
    public void clickEnterLink(){
        driver.findElement(ENTER_REGISTRATION).click();
    }


}
