package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PersonalCabinetPage {

    public WebDriver driver;
    private WebDriverWait wait;

    //кнопка "Выход"
    private final By EXIT_BUTTON = By.xpath(".//button[text()='Выход']");
    //информация в личном кабинете
    private final By PERSONAL_INFO = By.xpath(".//p[text()='В этом разделе вы можете изменить свои персональные данные']");
    //кнопка "Конструктор" в личном кабинете
    private final By CONSTRUCTOR = By.xpath(".//p[text()='Конструктор']");
    //логотип STELLAR BURGER в личном кабинете
    private final By STELLAR_BURGER = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']/a");

    public PersonalCabinetPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    @Step("Ожидаем загрузку страницы Личного кабинета")
    public void waitPersonalCabinetLoad(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(PERSONAL_INFO));
    }

    @Step ("Получаем текст информационного сообщения")
    public String getPersonalInfoText(){
        return driver.findElement(PERSONAL_INFO).getText();
    }

    @Step("Нажимаем на кнопку Конструктор из Личного кабинета")
    public void clickConstructorButton(){
        driver.findElement(CONSTRUCTOR).click();
    }

    @Step("Нажимаем на логотип STELLAR BURGER из личного кабинета")
    public void clickStellarBurgerLogo(){
        driver.findElement(STELLAR_BURGER).click();
    }

    @Step("Нажимаем на кнопку 'Выход'")
    public void clickLogOutButton(){
        driver.findElement(EXIT_BUTTON).click();
    }
}
