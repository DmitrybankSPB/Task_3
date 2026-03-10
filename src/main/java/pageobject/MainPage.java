package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    public WebDriver driver;
    //URL страницы
    private final String MAIN_URL = "https://stellarburgers.education-services.ru/";
    //кнопка "Личный кабинет"
    private final By PERSONAL_CABINET = By.xpath(".//p[contains (text(), 'Личный Кабинет')]");
    //кнопка "Зарегистрироваться"
    private final  By REGISTRATION = By.xpath(".//a[contains(text(), 'Зарегистрироваться')]");
    //поле ввода "Имя"
    private final By NAME = By.xpath(".//label[text()='Имя']/following-sibling::input");
    //поле ввода "Email"
    private final By EMAIL = By.xpath(".//label[text()='Email']/following-sibling::input");
    //поле ввода "Пароль"
    private final By PASSWORD = By.name("Пароль");
    //большая кнопка "Зарегистрироваться"
    private final By REGISTRATION_BIG_SECOND = By.xpath(".//button[text() = 'Зарегистрироваться']");
    //ошибка пароля
    private final By WRONG_PASSWORD = By.xpath(".//p[text() = 'Некорректный пароль']");
    //кнопка "Войти в аккаунт" на главной
    private final By LOG_IN_TO_ACCOUNT = By.xpath(".//button[text() = 'Войти в аккаунт']");
    //кнопка "Войти" на странице входа
    private final By ENTER_BUTTON = By.xpath(".//button[text()='Войти']");
    //кнопка "Войти" в форме регистрации
    private final By ENTER_REGISTRATION = By.xpath(".//p[text()='Уже зарегистрированы?']/a");
    //кнопка "Восстановить пароль"
    private final By RECOVER_PASSWORD = By.xpath(".//a[text()='Восстановить пароль']");
    //кнопка "Войти" через "Восстановить пароль"
    private final By ENTER_RECOVER = By.xpath(".//p[text()='Вспомнили пароль?']/a");
    //Кнопка "Конструктор"
    private final By CONSTRUCTOR = By.xpath(".//p[text()='Конструктор']");
    //Логотип STELLAR BURGERS
    private final By STELLAR_BURGERS = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']/a");
    //кнопка "Выход" в личном кабинете
    private final By EXIT = By.xpath(".//button[text() = 'Выход']");
    //кнопка "Булки"
    private final By BUNS = By.xpath(".//span[text()='Булки']");
    //кнопка "Соусы"
    private final By SAUCES = By.xpath(".//span[text()='Соусы']");
    //кнопка "Начинки"
    private final By FILLINGS = By.xpath(".//span[text()='Начинки']");

    public MainPage(WebDriver driver){
        this.driver = driver;
    }


}
