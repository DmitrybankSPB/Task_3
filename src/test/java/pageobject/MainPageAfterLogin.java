package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPageAfterLogin {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By MAKE_ORDER = By.xpath(".//button[text()='Оформить заказ']");

    public MainPageAfterLogin(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    @Step("Ждем загрузки главной страницы после логина")
    public void waitMainPageAfterLoginLoad(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(MAKE_ORDER));
    }

    @Step("Проверяем, что кнопка Оформить заказ отображается")
    public boolean isMakeOrderButtonDisplayed(){
        return driver.findElement(MAKE_ORDER).isDisplayed();
    }
}
