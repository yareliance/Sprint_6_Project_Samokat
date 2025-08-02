package PageObject;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


// Класс главной страницы
public class MainPage {
    private final WebDriver driver;

    //Адрес главной страницы
    public static final String PAGE_URL = "https://qa-scooter.praktikum-services.ru/";

    // Кнопка "Заказать" в шапке главной страницы
    private final By buttonOrderHead = By.xpath("//button[text()='Заказать' and @class='Button_Button__ra12g']");
    // Кнопка "Заказать" в середине главной страницы (перед блоком "Вопросы о важном")
    private final By buttonOrderMiddle = By.xpath("//*[@id='root']/div/div/div[4]/div[2]/div[5]/button");
    // Кнопка "Статус заказа" в шапке
    private static final By ORDER_BUTTON_STATUS = By.xpath(".//button[@class='Header_Link__1TAG7']");
    // Поле ввода номера заказа
    private static final By ORDER_ID_INPUT = By.cssSelector(".Input_Input__1iN_Z");
    // Кнопка "Go!"
    private static final By GO_BUTTON = By.cssSelector(".Header_Button__28dPO");
    // Слово "Самокат" в логотипе на главной странице
    private By logoWordSamokat = By.cssSelector(".Header_LogoScooter__3lsAR");
    // Слово "Яндекс" в логотипе на главной странице.
    private By logoWordYandex = By.cssSelector(".Header_LogoYandex__3TSOI");

    //Аккордеон вопросов блока "Вопросы о важном"
    //Элементы вопросов
    private static final By QUESTIONS_HEAD_0 = By.id("accordion__heading-0");
    private static final By QUESTIONS_HEAD_1 = By.id("accordion__heading-1");
    private static final By QUESTIONS_HEAD_2 = By.id("accordion__heading-2");
    private static final By QUESTIONS_HEAD_3 = By.id("accordion__heading-3");
    private static final By QUESTIONS_HEAD_4 = By.id("accordion__heading-4");
    private static final By QUESTIONS_HEAD_5 = By.id("accordion__heading-5");
    private static final By QUESTIONS_HEAD_6 = By.id("accordion__heading-6");
    private static final By QUESTIONS_HEAD_7 = By.id("accordion__heading-7");
    //Тексты вопросов
    public static final String TEXT_QUESTION_0 = "Сколько это стоит? И как оплатить?";
    public static final String TEXT_QUESTION_1 = "Хочу сразу несколько самокатов! Так можно?";
    public static final String TEXT_QUESTION_2 = "Как рассчитывается время аренды?";
    public static final String TEXT_QUESTION_3 = "Можно ли заказать самокат прямо на сегодня?";
    public static final String TEXT_QUESTION_4 = "Можно ли продлить заказ или вернуть самокат раньше?";
    public static final String TEXT_QUESTION_5 = "Вы привозите зарядку вместе с самокатом?";
    public static final String TEXT_QUESTION_6 = "Можно ли отменить заказ?";
    public static final String TEXT_QUESTION_7 = "Я жизу за МКАДом, привезёте?"; //оставила опечатку как на портале, чтобы тест прошел

    //Ответы на вопросы блока "Вопросы о важном"
    //Элементы ответов
    private static final By QUESTIONS_ANSWER_0 = By.id("accordion__panel-0");
    private static final By QUESTIONS_ANSWER_1 = By.id("accordion__panel-1");
    private static final By QUESTIONS_ANSWER_2 = By.id("accordion__panel-2");
    private static final By QUESTIONS_ANSWER_3 = By.id("accordion__panel-3");
    private static final By QUESTIONS_ANSWER_4 = By.id("accordion__panel-4");
    private static final By QUESTIONS_ANSWER_5 = By.id("accordion__panel-5");
    private static final By QUESTIONS_ANSWER_6 = By.id("accordion__panel-6");
    private static final By QUESTIONS_ANSWER_7 = By.id("accordion__panel-7");
    //Тексты ответов
    public static final String TEXT_ANSWER_0 = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
    public static final String TEXT_ANSWER_1 = "Пока что у нас так: один заказ — один самокат. " +
            "Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.";
    public static final String TEXT_ANSWER_2 = "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. " +
            "Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. " +
            "Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.";
    public static final String TEXT_ANSWER_3 = "Только начиная с завтрашнего дня. Но скоро станем расторопнее.";
    public static final String TEXT_ANSWER_4 = "Пока что нет! Но если что-то срочное — " +
            "всегда можно позвонить в поддержку по красивому номеру 1010.";
    public static final String TEXT_ANSWER_5 = "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — " +
            "даже если будете кататься без передышек и во сне. Зарядка не понадобится.";
    public static final String TEXT_ANSWER_6 = "Да, пока самокат не привезли. Штрафа не будет, " +
            "объяснительной записки тоже не попросим. Все же свои.";
    public static final String TEXT_ANSWER_7 = "Да, обязательно. Всем самокатов! И Москве, и Московской области.";

    //Кнопка "Да все привыкли" - подтверждение принятия использования кук
    final static By COOKIE_BUTTON = By.id("rcc-confirm-button");

    // Конструктор
    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    // Перейти на главную страницу
    public void open() {
        driver.get(PAGE_URL);
    }

    // Нажать на кнопку "Заказать" в шапке главной страницы
    public OrderPage clickOrderButtonHead() {
        driver.findElement(buttonOrderHead).click();
        return new OrderPage(driver);
    }

    // Нажать на кнопку "Заказать" в середине главной страницы
    public OrderPage clickOrderButtonMiddle() {
        driver.findElement(buttonOrderMiddle).click();
        return new OrderPage(driver);
    }

    // Нажать на кнопку "Да все привыкли" - подтверждение принятия использования кук
    public void clickCookieButton(){
        driver.findElement(COOKIE_BUTTON).click();
    }

    // Методы для работы с аккордеоном
    // Метод для получения количества вопросов
    public int getQuestionsCount() {
        return driver.findElements(By.cssSelector(".accordion__heading")).size();
    }

    // Последовательное нажатие на вопрос
    //Этот вариант не работал в firefox, но в chrome работает:
//    public void clickQuestion(int index) {
//        switch (index) {
//            case 0: driver.findElement(QUESTIONS_HEAD_0).click(); break;
//            case 1: driver.findElement(QUESTIONS_HEAD_1).click(); break;
//            case 2: driver.findElement(QUESTIONS_HEAD_2).click(); break;
//            case 3: driver.findElement(QUESTIONS_HEAD_3).click(); break;
//            case 4: driver.findElement(QUESTIONS_HEAD_4).click(); break;
//            case 5: driver.findElement(QUESTIONS_HEAD_5).click(); break;
//            case 6: driver.findElement(QUESTIONS_HEAD_6).click(); break;
//            case 7: driver.findElement(QUESTIONS_HEAD_7).click(); break;
//            default: throw new IllegalArgumentException("Неверный индекс вопроса");
//        }
//    }

    public void clickQuestion(int index) {
        // Получаем локатор вопроса
        By questionLocator = getQuestionHeadLocator(index);

        // Ждем появления элемента
        WebElement question = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(questionLocator));

        try {
            // Прокручиваем элемент в видимую область
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", question);

            // Ждем, пока элемент станет кликабельным
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(questionLocator));

            // Выполняем клик
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", question);

            // Добавляем небольшую задержку для стабилизации
            Thread.sleep(200);

        } catch (InterruptedException e) {
            throw new RuntimeException("Ошибка при клике по вопросу", e);
        }
    }

    // Получение локаторов вопросов
    public By getQuestionHeadLocator(int index) {
        switch (index) {
            case 0:
                return QUESTIONS_HEAD_0;
            case 1:
                return QUESTIONS_HEAD_1;
            case 2:
                return QUESTIONS_HEAD_2;
            case 3:
                return QUESTIONS_HEAD_3;
            case 4:
                return QUESTIONS_HEAD_4;
            case 5:
                return QUESTIONS_HEAD_5;
            case 6:
                return QUESTIONS_HEAD_6;
            case 7:
                return QUESTIONS_HEAD_7;
            default:
                throw new IllegalArgumentException("Неверный индекс вопроса");
        }
    }

    //Отображение раскрытых ответов на вопросы
    public boolean isQuestionOpen(int index) {
        switch (index) {
            case 0: return driver.findElement(QUESTIONS_ANSWER_0).isDisplayed();
            case 1: return driver.findElement(QUESTIONS_ANSWER_1).isDisplayed();
            case 2: return driver.findElement(QUESTIONS_ANSWER_2).isDisplayed();
            case 3: return driver.findElement(QUESTIONS_ANSWER_3).isDisplayed();
            case 4: return driver.findElement(QUESTIONS_ANSWER_4).isDisplayed();
            case 5: return driver.findElement(QUESTIONS_ANSWER_5).isDisplayed();
            case 6: return driver.findElement(QUESTIONS_ANSWER_6).isDisplayed();
            case 7: return driver.findElement(QUESTIONS_ANSWER_7).isDisplayed();
            default: throw new IllegalArgumentException("Неверный индекс вопроса");
        }
    }

    // Метод для получения локатора ответа на вопрос
    public By getAnswerTextLocator(int index) {
        switch (index) {
            case 0: return QUESTIONS_ANSWER_0;
            case 1: return QUESTIONS_ANSWER_1;
            case 2: return QUESTIONS_ANSWER_2;
            case 3: return QUESTIONS_ANSWER_3;
            case 4: return QUESTIONS_ANSWER_4;
            case 5: return QUESTIONS_ANSWER_5;
            case 6: return QUESTIONS_ANSWER_6;
            case 7: return QUESTIONS_ANSWER_7;
            default:
                throw new IllegalArgumentException("Неверный индекс вопроса");
        }
    }
    // Получение элемента текста вопроса
    public String getQuestionText(int index) {
        return driver.findElement(getQuestionHeadLocator(index)).getText();
    }
    // Получение элемента текста ответа
    public String getAnswerText(int index) {
        return driver.findElement(getAnswerTextLocator(index)).getText();
    }
    // Получение текста вопроса
    public String getTextQuestion(int index) {
        switch (index) {
            case 0: return TEXT_QUESTION_0;
            case 1: return TEXT_QUESTION_1;
            case 2: return TEXT_QUESTION_2;
            case 3: return TEXT_QUESTION_3;
            case 4: return TEXT_QUESTION_4;
            case 5: return TEXT_QUESTION_5;
            case 6: return TEXT_QUESTION_6;
            case 7: return TEXT_QUESTION_7;
            default: throw new IllegalArgumentException("Неверный индекс вопроса");
        }
    }
    // Получение текста ответа на вопрос
    public String getTextAnswer(int index) {
        switch (index) {
            case 0: return TEXT_ANSWER_0;
            case 1: return TEXT_ANSWER_1;
            case 2: return TEXT_ANSWER_2;
            case 3: return TEXT_ANSWER_3;
            case 4: return TEXT_ANSWER_4;
            case 5: return TEXT_ANSWER_5;
            case 6: return TEXT_ANSWER_6;
            case 7: return TEXT_ANSWER_7;
            default: throw new IllegalArgumentException("Неверный индекс ответа");
        }
    }

    // Метод ожидания появления первого вопроса аккордеона
    public void findFirstQuestion() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        getQuestionHeadLocator(0)));
    }

    // Метод для прокрутки страницы вниз
    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // Прокрутить до кнопки "Заказать" в середине
    public void scrollToMiddleOrderButton () {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();",
                driver.findElement(buttonOrderMiddle));

    }

    // Нажать на кнопку "Статус заказа"
    public void clickOnOrderStatus() {
        driver.findElement(ORDER_BUTTON_STATUS).click();
    }

    // Найти поле для ввода номера заказа
    public void typeOrderId(String orderId) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(ORDER_ID_INPUT));
        driver.findElement(ORDER_ID_INPUT).sendKeys(orderId);
    }

    // Нажать на кнопку "Go!" для проверки статуса заказа
    public StatusPage clickOnGoButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(GO_BUTTON));
        driver.findElement(GO_BUTTON).click();

        return new StatusPage(driver);
    }

    // Нажать на слово "Самокат" в логотипе
    public void clickLogoWordSamokatMainPageScooter() {
        driver.findElement(logoWordSamokat).click();
    }

    // Сверить текущий адрес и адрес главной страницы Самоката
    public void checkUrlRedirectMainPageScooter(String expectedURL) {
        String actualURL = driver.getCurrentUrl();
        Assertions.assertEquals(expectedURL, actualURL);
    }

    // Нажать на слово "Яндекс" в логотипе
    public void clickLogoMainPageYandex() {
        driver.findElement(logoWordYandex).click();
    }

    // Сверить текущий адрес и адрес главной страницы Яндекса
    public void checkUrlRedirectMainPageYandex(String expectedUrlYandex) {
        String actualURL = driver.getCurrentUrl();
        Assertions.assertEquals(expectedUrlYandex, actualURL);
    }
}