package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RecoveryPage {

    public WebDriver driver;
    private WebDriverWait wait;

    //поле ввода "Email"
    private final By EMAIL = By.xpath(".//label[text()='Email']/following-sibling::input");
    //кнопка "Восстановить"
    private final By RECOVER = By.xpath(".//button[text()='Восстановить']");
    //кнопка "Войти" через "Восстановить пароль"
    private final By ENTER_RECOVER = By.xpath(".//p[text()='Вспомнили пароль?']/a");

    public RecoveryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    @Step("Нажимаем на кнопку Восстановить пароль")
    public void clickEnterRecoveryButton(){
        driver.findElement(ENTER_RECOVER).click();
    }

    @Step("Ожидаем загрузку страницы восстановления пароля")
    public void waitRecoveryForm() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(RECOVER));
    }
}
