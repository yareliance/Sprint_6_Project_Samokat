package PageObject;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;

public class OrderPageValidationTest {
    @RegisterExtension
    private DriverExtension extension = new DriverExtension();


    // Проверки заполнения полей при создании заказа (пример на одном поле)

    // Появление сообщения "Введите корректное имя" при заполнении поля "Имя"
    @ParameterizedTest
    @ValueSource(strings = {"", "Анна-Мария-Луиза", "a", "12345678901234567890"})
    void testInvalidName(String invalidName) {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickCookieButton();
        mainPage.clickOrderButtonHead();
        OrderPage orderPage = new OrderPage(driver);

        orderPage.inputName(invalidName);
        orderPage.clickButtonNext();
        Assertions.assertTrue(orderPage.getErrorNameMessage().isDisplayed());
    }

}
