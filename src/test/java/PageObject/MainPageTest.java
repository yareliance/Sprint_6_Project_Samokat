package PageObject;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class MainPageTest {

    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

//    @ParameterizedTest(name = "Тест загрузки страницы в браузере {0}")
//    @ValueSource(ints = {0})
//    public void testPageLoad() {
//        WebDriver driver = extension.getDriver();
//        var mainPage = new MainPage(driver);
//
//        try {
//            mainPage.open();
//            assertEquals(MainPage.PAGE_URL, extension.getDriver().getCurrentUrl());
//        } catch (Exception e) {
//            e.printStackTrace();
//            fail("Ошибка при выполнении теста: " + e.getMessage());
//        }
//    }
//
//    @ParameterizedTest(name = "Тест принятия cookies в браузере {0}")
//    @ValueSource(ints = {0})
//    public void testCookieAccept() {
//        WebDriver driver = extension.getDriver();
//        var mainPage = new MainPage(driver);
//
//        mainPage.open();
//        mainPage.clickCookieButton();
//
//        // Основная проверка - ожидание исчезновения кнопки
//        new WebDriverWait(extension.getDriver(), Duration.ofSeconds(5))
//                .until(ExpectedConditions.invisibilityOfElementLocated(MainPage.COOKIE_BUTTON));
//    }

//    @ParameterizedTest(name = "Тест работы аккордеона вопросов в браузере {0}")
//    @ValueSource(ints = {0})


    @Test

    public void testQuestionsAccordion() {
        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickCookieButton();
        mainPage.scrollToBottom();

        mainPage.findFirstQuestion();

        // Получаем количество доступных вопросов
        int questionCount = mainPage.getQuestionsCount();

        // Проверяем, что на странице есть хотя бы один вопрос
        Assertions.assertTrue(questionCount > 0, "На странице нет вопросов в аккордеоне");

        // Проверяем, что количество вопросов соответствует ожидаемому
        Assertions.assertEquals(8, questionCount, "Неверное количество вопросов в аккордеоне");

        // Проверяем каждый вопрос
        for (int i = 0; i < questionCount; i++) {

            // Открываем вопрос
            mainPage.clickQuestion(i);

            // Проверяем, что вопрос открылся
            Assertions.assertTrue(mainPage.isQuestionOpen(i),
                    "Вопрос " + i + " не открылся");

            // Проверяем соответствие текста вопроса
            String actualQuestion = mainPage.getQuestionText(i);
            Assertions.assertEquals(actualQuestion, mainPage.getTextQuestion(i),
                    "Текст вопроса " + i + " не соответствует ожидаемому");

            // Проверяем соответствие текста ответа
            String actualAnswer = mainPage.getAnswerText(i);
            Assertions.assertEquals(actualAnswer, mainPage.getTextAnswer(i),
                    "Текст ответа " + i + " не соответствует ожидаемому");
        }
    }

}
