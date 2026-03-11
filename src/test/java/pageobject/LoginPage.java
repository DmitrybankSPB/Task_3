package pageobject;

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

}
