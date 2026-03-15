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

    //кнопка "Оформить заказ"
    private final By MAKE_ORDER = By.xpath(".//button[text()='Оформить заказ']");
    //Кнопка "Личный кабинет"
    private final By PERSONAL_CABINET = By.xpath(".//p[text()='Личный Кабинет']");
    //Сообщение "Соберите бургер"
    private final By COLLECT_BURGER = By.xpath(".//h1[text()='Соберите бургер']");
    //кнопка "Булки"
    private final By BUNS = By.xpath("//span[text()='Булки']/parent::div");
    //кнопка "Соусы"
    private final By SAUCES = By.xpath(".//span[text()='Соусы']/parent::div");
    //кнопка "Начинки"
    private final By FILLINGS = By.xpath(".//span[text()='Начинки']/parent::div");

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

    @Step("Нажимаем на кнопку Личный Кабинет")
    public void clickPersonalCabinetButon(){
        driver.findElement(PERSONAL_CABINET).click();
    }

    @Step ("Проверяем, что сообщение 'Соберите бургер' видимо")
    public boolean isCollectBurgerDisplayed(){
        return driver.findElement(COLLECT_BURGER).isDisplayed();
    }

    @Step ("Получаем текст сообщения о необходимости собрать бургер")
    public String getCollectBurgerText(){
        return driver.findElement(COLLECT_BURGER).getText();
    }

    @Step("Проверяем, что вкладка 'Булки' активна")
    public boolean isBunsTabActive(){
        return driver.findElement(BUNS).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step("Ждем пока вкладка 'Булки' загрузится")
    public void waitBunsLoad(){
        wait.until(ExpectedConditions.attributeContains(driver.findElement(BUNS),
                "class", "tab_tab_type_current"));
    }

    @Step("Проверяем, что вкладка 'Соусы' активна")
    public boolean isSaucesTabActive(){
        return driver.findElement(SAUCES).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step("Проверяем, что вкладка 'Начинки' активна")
    public boolean isFillingsTabActive(){
        return driver.findElement(FILLINGS).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step ("Выбираем раздел булки")
    public void clickBuns() {
        driver.findElement(BUNS).click();
    }

    @Step ("Выбираем раздел Соусы")
    public void clickSauces() {
        driver.findElement(SAUCES).click();
    }

    @Step ("Выбираем раздел Начинки")
    public void clickFillings(){
        driver.findElement(FILLINGS).click();
    }

}
