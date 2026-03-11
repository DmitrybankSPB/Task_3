package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage {

    public WebDriver driver;

    //поле ввода "Email"
    private final By EMAIL = By.xpath(".//label[text()='Email']/following-sibling::input");
    //кнопка "Восстановить"
    private final By RECOVER = By.xpath(".//button[text()='Восстановить']");
    //кнопка "Войти" через "Восстановить пароль"
    private final By ENTER_RECOVER = By.xpath(".//p[text()='Вспомнили пароль?']/a");
}
