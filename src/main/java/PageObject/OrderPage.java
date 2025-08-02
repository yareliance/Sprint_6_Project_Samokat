package PageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Класс страницы заказа
public class OrderPage {
    private final WebDriver driver;

    //Заголовок окна создания заказа
    private static final By ORDER_HEADER = By.className("Order_Header__BZXOb");
    //Поля первого экрана для заказа самоката
    // Поле "* Имя"
    private final By inputClientName = By.xpath(".//input[@placeholder='* Имя']");
    // Поле "* Фамилия"
    private final By inputClientLastName = By.xpath(".//input[@placeholder='* Фамилия']");
    // Поле "* Адрес: куда привезти заказ"
    private final By inputClientAddress = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    // Поле "* Станция метро"
    private final By inputClientMetro = By.xpath(".//input[@placeholder='* Станция метро']");
    // Поле "* Телефон: на него позвонит курьер"
    private final By inputClientPhone = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private static final By ORDER_BUTTON_NEXT = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");

    //Поля второго экрана для заказа самоката
    // Поле "* Когда привезти самокат"
    private final By inputOrderDate = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    // Выпадающий список "* Срок аренды"
    private final By inputDurationRent = By.xpath(".//div[@class='Dropdown-placeholder']");


    //
    private final By selectOrderCountDate = By.xpath(".//div[@class='Dropdown-menu']/div[2]");


    // Заголовок поля с чек-боксами "Выбор цвета самоката"
    private final By selectOrderColour = By.className("Order_Title__3EKne");
    // Чек-бокс "Чёрный жемчуг"
    private final By colourBlack = By.id("black");
    // Чек-бокс "Серая безысходность"
    private final By colourGrey = By.id("grey");


    // Поле "Комментарий для курьера"
    private final By inputComment = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    //Кнопка "Заказать"
    static final By ORDER_BUTTON_COMPLETE = By.xpath("(//*[text()='Заказать'])[2]");
    //Кнопка "Да" в попапе после заполнения доп.инфо о сроке аренды, цвете самоката и комментарии курьеру после нажатия кнопки "Заказать"
    static final By POPUP_CONFIRM_ORDER_BUTTON_YES = By.xpath("(//*[@class='Order_Modal__YZ-d3']//button)[2]");
    //Заголовок попапа о подтверждении оформления заказа "Хотите оформить заказ?"
    private static final By POPUP_CONFIRM_ORDER_HEADER = By.xpath(".//div[@class='Order_ModalHeader__3FDaJ']");
    //Заголовок попапа после создания заказа
    private static final By POPUP_HEADER_AFTER_MAKE_ORDER = By.xpath(".//div[text()='Заказ оформлен']");
    //Кнопка "Посмотреть статус заказа"
    static final By FINAL_ORDER_STATUS_BUTTON = By.xpath("//button[text()='Посмотреть статус']");

    //Методы
    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    //Заполнить поле Имя
    public void inputName(String newName){
        driver.findElement(inputClientName).sendKeys(newName);
    }
    //Заполнить поле Фамилия
    public void inputLastName(String newLastName){
        driver.findElement(inputClientLastName).sendKeys(newLastName);
    }
    //Заполнить поле адреса куда привезти заказ
    public void inputOrderAddress(String newAddress){
        driver.findElement(inputClientAddress).sendKeys(newAddress);
    }
    //Заполнить метро
    public void inputOrderMetro(int n){
        driver.findElement(inputClientMetro).click();
        for(int i = 0; i < n; i++) {
            driver.findElement(inputClientMetro).sendKeys(Keys.DOWN);
        }
        driver.findElement(inputClientMetro).sendKeys(Keys.ENTER);
    }
    //Заполнить телефон
    public void inputOrderPhone(String newTelephone){
        driver.findElement(inputClientPhone).sendKeys(newTelephone);
    }
    //Нажать кнопку "Далее"
    public void clickButtonNext(){
        driver.findElement(ORDER_BUTTON_NEXT).click();
    }

    //Последовательность ввода первичных данных о заказе
    public void inputFirstOrderPage(String firstName, String lastName, String address, String phone){
        inputName(firstName);
        inputLastName(lastName);
        inputOrderAddress(address);
        inputOrderMetro(1);
        inputOrderPhone(phone);
//        clickButtonNext();
    }

    //Ввести дату когда привезти самокат
    public void inputOrderDate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy"); // формат даты
        String date = LocalDate.now().plusDays(2).format(formatter); // получаем текущую дату, прибавляем к ней 2 дня и форматируем
        driver.findElement(inputOrderDate).sendKeys(date);
        driver.findElement(inputOrderDate).sendKeys(Keys.ENTER);
    }


    public void inputOrderCountDate(){
        driver.findElement(inputDurationRent).click();
        driver.findElement(selectOrderCountDate).click();
    }

    //Нажать на чек-бокс цвета самоката "черный жемчуг"
    public void inputOrderColour(){
        driver.findElement(colourBlack).click();
    }

    //Заполнить поле комментария
    public void inputComment(String newComment){
        driver.findElement(inputComment).sendKeys(newComment);
    }

    //Нажать кнопку "Заказать"
    public void clickButtonComplete(){
        driver.findElement(ORDER_BUTTON_COMPLETE).click();
    }

    //Нажать кнопку "Да" для подтверждения заказа
    public void clickButtonConfirmYes(){
        driver.findElement(POPUP_CONFIRM_ORDER_BUTTON_YES).click();
    }

    //Последовательность действий на второй странице оформления заказа
    public void inputSecondOrderPage(String comment){
        inputOrderDate();
        inputOrderCountDate();
        inputOrderColour();
        inputComment(comment);
//        clickButtonComplete();
//        clickButtonConfirmYes();
    }


//Кнопка "Посмотреть статус" отображается
    public WebElement getLookStatusButton(){
        try {
            return driver.findElement(FINAL_ORDER_STATUS_BUTTON);
        } catch (NoSuchElementException e) {
            throw new RuntimeException("Кнопка статуса заказа не найдена на странице", e);
        }
    }

    // Метод для поиска сообщения об ошибке при вводе некорректного имени

    public WebElement getErrorNameMessage() {
        return driver.findElement(NameErrorMessage());
    }

    private static By NameErrorMessage() {
        return By.xpath("//div[contains(@class, 'Input_ErrorMessage__3HvIb') and text()='Введите корректное имя']");
    }
}

