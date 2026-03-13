package utils;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory {

    public static WebDriver createDriver() {

        String browser = System.getProperty("browser", "chrome");

        switch (browser.toLowerCase()){

            case "yandex":

                ChromeOptions yandexOptions = new ChromeOptions();
                yandexOptions.setBinary("C:\\Users\\BSPB\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
                WebDriverManager.chromedriver().browserVersion("144").setup();
                WebDriver yandexDriver = new ChromeDriver(yandexOptions);
                yandexDriver.manage().window().setSize(new Dimension(1920, 1080));
                return yandexDriver;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                WebDriver chromeDriver = new ChromeDriver(chromeOptions);
                chromeDriver.manage().window().setSize(new Dimension(1920, 1080));
                return chromeDriver;
        }
    }
}
