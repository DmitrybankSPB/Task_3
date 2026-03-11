package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    public WebDriver driver;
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
    }


}
