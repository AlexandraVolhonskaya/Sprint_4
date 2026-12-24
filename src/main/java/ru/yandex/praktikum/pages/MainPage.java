package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;//драйвер для управления браузером чтоб нажимать кнопки
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver; //поле-коробка для драйвера

    // Адрес главной страницы Самоката
    private String url = "https://qa-scooter.praktikum-services.ru/";

    //АДРЕСА ЭЛЕМЕНТОВ ГЛАВНОЙ СТРАНИЦЫ
    // Кнопка куки «да все привыкли»
    private By cookieButton = By.className("App_CookieButton__3cvqF");
    // Кнопка «Заказать» вверху страницы
    private By orderButtonTop = By.cssSelector(".Header_Nav__AGCXC .Button_Button__ra12g");//это путь через родителя тк класс кнопки не уникальный.Сначала указала родителя.Затем наш класс
    // Кнопка «Заказать» внизу страницы
    private By orderButtonLow = By.className("Button_Middle__1CSJM");
    //ВОПРОСЫ О ВАЖНОМ
    // Вопросы (все 8 штук, выбираем по номеру)
    private By questions = By.className("accordion__button");
    // Ответы (все 8 штук, выбираем по номеру)
    private By answers = By.className("accordion__panel");

    //КОНСТРУКТОР-тот кто кладет в коробку драйвер
    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    //МЕТОДЫ.Действия на главной странице
    public void open() {
        driver.get(url);
    }
    // Нажать «да все привыкли» где куки
    public void cookieConsent() {
        driver.findElement(cookieButton).click();
    }
    // Нажать «Заказать» вверху страницы
    public void clickOrderButtonTop() {
        driver.findElement(orderButtonTop).click();
    }
    // Прокрутить вниз и нажать «Заказать» внизу страницы
    public void clickOrderButtonLow() {
        WebElement button = driver.findElement(orderButtonLow);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", button);
        button.click();
    }
    // Прокрутить к вопросу с номером index (с 0) и нажать на него
    public void clickQuestion(int index) {
        WebElement question = driver.findElements(questions).get(index);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", question);
        question.click();//индекс нужен тк id вопросов постоянно меняется
    }
    // Дождаться, пока ответ с номером index (с 0) станет видимым, и вернуть его текст
    public String getAnswerText(int index) {
        WebElement answer = driver.findElements(answers).get(index);
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(answer));//явное ожидание
        return answer.getText();
    }
}