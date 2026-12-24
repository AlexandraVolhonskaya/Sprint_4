package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;//драйвер для управления браузером чтоб нажимать кнопки
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private WebDriver driver; //поле-коробка для драйвера

    //АДРЕСА ЭЛЕМЕНТОВ. ФОРМА «ДЛЯ КОГО САМОКАТ»
    // Поле «Имя»
    private By nameField = By.xpath("//input[@placeholder='* Имя']");
    // Поле «Фамилия»
    private By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    // Поле «Адрес»
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    // Поле «Станция метро»
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    // Варианты станций в выпадающем списке метро (появляются после клика в поле)
    private By metroOptions = By.className("Order_SelectOption__82bhS");
    // Поле «Телефон»
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка «Далее»
    private By nextButton = By.xpath("//button[text()='Далее']");

    //АДРЕСА ЭЛЕМЕНТОВ.ФОРМА «ПРО АРЕНДУ»
    // Поле «Когда привезти самокат»
    private By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    // Поле «Срок аренды» (по клику открывается список)
    private By rentPeriodField = By.xpath("//div[text()='* Срок аренды']");
    // Чекбокс «чёрный жемчуг»
    private By blackColorCheckbox = By.id("black");
    // Чекбокс «серая безысходность»
    private By greyColorCheckbox = By.id("grey");
    // Поле «Комментарий для курьера»
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    // Кнопка «Заказать» под формой (не в шапке!)
    private By orderButton = By.xpath("//div[contains(@class,'Order_Buttons')]/button[text()='Заказать']");

    //АДРЕСА ЭЛЕМЕНТОВ.ВСПЛЫВАЮЩИЕ ОКНА
    // Кнопка «Да» в окне «Хотите оформить заказ?»
    private By yesButton = By.xpath("//button[text()='Да']");
    // Заголовок окна «Заказ оформлен»
    private By orderSuccessHeader = By.xpath("//div[contains(@class,'Order_ModalHeader') and contains(text(),'Заказ оформлен')]");

    //КОНСТРУКТОР-тот кто кладет в коробку драйвер
    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    //МЕТОДЫ.Действия в ФОРМЕ «ДЛЯ КОГО САМОКАТ»
    // Ввести имя
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);//ищем поле и вводим имя
    }
    // Ввести фамилию
    public void setSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }
    // Ввести адрес
    public void setAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }
    // Выбрать станцию метро
    public void selectMetro(String station) {
        driver.findElement(metroField).click();//найти поле и кликнуть по нему
        new WebDriverWait(driver, Duration.ofSeconds(10))//создали ждуна 10сек
                .until(ExpectedConditions.visibilityOfElementLocated(metroOptions)); // ждём грузим список станций
        driver.findElement(metroField).sendKeys(station);                            // теперь печатаем
        By stationOption = By.xpath("//div[text()='" + station + "']");// ищем нужный адрес станции в списке
        new WebDriverWait(driver, Duration.ofSeconds(3))//снова создали ждуна 3сек
                .until(ExpectedConditions.elementToBeClickable(stationOption))//ждем пока станцию можно нажать
                .click();
    }
    // Ввести телефон
    public void setPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }
    // Нажать «Далее»
    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    //МЕТОДЫ.Действия в ФОРМЕ «ПРО АРЕНДУ»
    // Ввести дату и нажать Enter, чтобы закрылся календарь
    public void setDate(String date) {
        driver.findElement(dateField).sendKeys(date, Keys.ENTER);
    }
    // Открыть список «Срок аренды», дождаться нужный вариант по тексту и выбрать его («сутки», «трое суток»…)
    public void selectRentPeriod(String period) {
        driver.findElement(rentPeriodField).click();//ищем поле и кликаем
        By periodOption = By.xpath("//div[text()='" + period + "']");// собираем адрес варианта
        new WebDriverWait(driver, Duration.ofSeconds(3))//создали ждуна 3сек
                .until(ExpectedConditions.elementToBeClickable(periodOption))//ждем пока нужный варинат загрузится
                .click();
    }
    // Отметить цвет: "black" — чёрный жемчуг, иначе серая безысходность
    public void selectColor(String color) {
        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
        } else {
            driver.findElement(greyColorCheckbox).click();
        }
    }
    // Ввести комментарий для курьера
    public void setComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }
    // Нажать «Заказать» под формой
    public void clickOrder() {
        driver.findElement(orderButton).click();
    }

    //МЕТОДЫ.Действия. ВСПЛЫВАЮЩИЕ ОКНА
    // Нажать «Да» в окне «Хотите оформить заказ?»
    public void clickYes() {
        driver.findElement(yesButton).click();
    }
    // Проверка: появилось ли окно «Заказ оформлен» (ждём до 5 секунд)
    public boolean isOrderSuccessVisible() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(orderSuccessHeader))
                .isDisplayed();
    }

    //POM. Несколько действий одной командой
    // Заполнить форму «Для кого самокат» и нажать «Далее»
    public void fillCustomerForm(String name, String surname, String address, String station, String phone) {
        setName(name);
        setSurname(surname);
        setAddress(address);
        selectMetro(station);
        setPhone(phone);
        clickNext();
    }
    // Заполнить форму «Про аренду» и нажать «Заказать»
    public void fillRentForm(String date, String period, String color, String comment) {
        setDate(date);
        selectRentPeriod(period);
        selectColor(color);
        setComment(comment);
        clickOrder();
    }
}
