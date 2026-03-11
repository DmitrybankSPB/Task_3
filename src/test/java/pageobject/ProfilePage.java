package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage {

    public WebDriver driver;

    //кнопка "Выход"
    private final By EXIT_BUTTON = By.xpath(".//button[text()='Выход']");
}
