package PageObject;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class ClickLogoTest {

    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

        String expectedUrlMain = "https://qa-scooter.praktikum-services.ru/";
        String expectedUrlYandex = "https://dzen.ru/?yredirect=true";


        @Test
        public void clickLogoWordSamokatRedirectToMainPageScooter() {
            WebDriver driver = extension.getDriver();
            var mainPage = new MainPage(driver);

            mainPage.open();
            mainPage.clickOrderButtonHead(); //для очевидного возврата на главную страницу

            mainPage.clickLogoWordSamokatMainPageScooter();
            mainPage.checkUrlRedirectMainPageScooter(expectedUrlMain);
        }

        @Test
        public void clickLogoWordYandexRedirectToMainPageYandex() {
            WebDriver driver = extension.getDriver();
            var mainPage = new MainPage(driver);

            mainPage.open();

            // Сохраняем текущий handle окна
            String originalWindow = driver.getWindowHandle();

            mainPage.clickLogoMainPageYandex();

//            // Получение исходного идентификатора вкладки
//            String originalWindow = driver.getWindowHandle();

            Set<String> windowHandles =driver.getWindowHandles();
            // Переключение на новую вкладку
            for (String window : windowHandles) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            // Добавляем явное ожидание загрузки страницы
            new WebDriverWait(extension.getDriver(), Duration.ofSeconds(5))
                .until(ExpectedConditions.urlContains(expectedUrlYandex));

            mainPage.checkUrlRedirectMainPageYandex(expectedUrlYandex);
        }

}
