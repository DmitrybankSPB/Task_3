package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    public WebDriver driver;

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


}
