package PageObject;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.MethodSource;


import java.util.stream.Stream;

public class OrderPageTest {

    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    // Метод для создания потока тестовых данных
    public static Stream<Object[]> testData() {
        return Stream.of(
                new Object[]{"Иван", "Иванов", "Москва, ул. Ленина, д. 1", "+79991234567", "Будьте внимательны"},
                new Object[]{"Петр", "ПетровВасечкин", "Санкт-Петербург, ул. Пушкина, д. 23", "+79997654321", "Проверьте данные"},
                new Object[]{"АннаМария", "Сидорова", "Мурманск, проспект Мира, стр. 3Г", "+79999876543", "Очень срочно"}
                );
    }

    @ParameterizedTest(name = "Создание заказа через верхнюю кнопку с данными {0}, {1}, {2}, {3}")
    @MethodSource("testData")
    void testCreateOrderHeadButton(String firstName, String lastName, String address, String phone, String comment) {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickCookieButton();
        mainPage.clickOrderButtonHead();

        OrderPage orderPage = new OrderPage(driver);

        orderPage.inputFirstOrderPage(firstName, lastName, address, phone);
        orderPage.clickButtonNext();

        orderPage.inputSecondOrderPage(comment);
        orderPage.clickButtonComplete();
        orderPage.clickButtonConfirmYes();

        Assertions.assertTrue(orderPage.getLookStatusButton().isDisplayed());
    }

    @ParameterizedTest(name = "Создание заказа через среднюю кнопку с данными {0}, {1}, {2}, {3}")
    @MethodSource("testData")
    void testCreateOrderMiddleButton(String firstName, String lastName, String address, String phone, String comment) throws InterruptedException {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickCookieButton();
        mainPage.scrollToMiddleOrderButton();

        // Добавляем паузу для визуального контроля
        Thread.sleep(3000); // Пауза 3 секунды

        mainPage.clickOrderButtonMiddle();

        OrderPage orderPage = new OrderPage(driver);

        orderPage.inputFirstOrderPage(firstName, lastName, address, phone);
        orderPage.clickButtonNext();

        orderPage.inputSecondOrderPage(comment);
        orderPage.clickButtonComplete();
        orderPage.clickButtonConfirmYes();

        Assertions.assertTrue(orderPage.getLookStatusButton().isDisplayed());
    }

}
