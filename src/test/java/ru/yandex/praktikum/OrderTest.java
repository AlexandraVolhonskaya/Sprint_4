package ru.yandex.praktikum;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.OrderPage;

import static org.junit.Assert.assertTrue;

//Параметризация как наклейка на Класс: «запускай меня по таблице данных»
@RunWith(Parameterized.class)
public class OrderTest {
    private WebDriver driver; // коробка для драйвера

    // КОРОБКИ ДЛЯ ОДНОЙ СТРОКИ ДАННЫХ
    private final String button;   // через какую кнопку «Заказать» входим: "top" или "low"
    private final String name;     // имя
    private final String surname;  // фамилия
    private final String address;  // адрес
    private final String station;  // станция метро
    private final String phone;    // телефон
    private final String date;     // дата доставки
    private final String period;   // срок аренды
    private final String color;    // цвет: "black" или "grey"
    private final String comment;  // комментарий курьеру

    // КОНСТРУКТОР: JUnit сам берёт одну строку из таблицы и кладёт данные в коробки
    public OrderTest(String button, String name, String surname, String address, String station,
                     String phone, String date, String period, String color, String comment) {
        this.button = button;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.station = station;
        this.phone = phone;
        this.date = date;
        this.period = period;
        this.color = color;
        this.comment = comment;
    }

    // ТАБЛИЦА ДАННЫХ: 2 строки = тест запустится 2 раза
    // 1-й раз: верхняя кнопка + данные Анны, 2-й раз: нижняя кнопка + данные Петра
    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][]{
                {"top", "Анна", "Иванова", "Москва, ул. Ленина, 5", "Черкизовская", "+79991234567", "25.12.2026", "сутки",
                        "black", "Позвоните заранее"},
                {"low", "Пётр", "Смирнов", "Москва, пр. Мира, 10", "Сокольники", "+79997654321", "30.12.2026", "трое суток",
                        "grey", "Жду самокат!"},
        };
    }

    // ПЕРЕД каждым запуском открываем браузер Chrome
    // Тест сдаётся с Chrome. В Chrome падает на окне «Заказ оформлен» — баг: кнопка «Да» не работает.
    // В Firefox все проходит (проверено 24.12): для запуска заменить на driver = new FirefoxDriver();
    @Before
    public void setUp() {
        driver = new ChromeDriver();
    }

    // ТЕСТ: оформляем заказ и проверяем, что появилось окно «Заказ оформлен»
    @Test
    public void orderScooterSuccess() {
        MainPage mainPage = new MainPage(driver);   // создали объект «главная страница» и передали ему драйвер (в браузере пока ничего)
        mainPage.open();                            // браузер открыл главную страницу
        mainPage.cookieConsent();                   // убрали плашку куки

        // УСЛОВИЕ: если в коробке button "top" — жмём верхнюю кнопку, иначе нижнюю
        if (button.equals("top")) {
            mainPage.clickOrderButtonTop();         // жмём верхнюю кнопку «Заказать»
        } else {
            mainPage.clickOrderButtonLow();         // жмём нижнюю кнопку «Заказать» (прокрутка спрятана внутри метода в MainPage)
        }

        OrderPage orderPage = new OrderPage(driver);                        // создали объект «страница заказа» (саму страницу уже открыла кнопка)
        orderPage.fillCustomerForm(name, surname, address, station, phone); // шаг: заполнили форму «Для кого самокат» и нажали «Далее»
        orderPage.fillRentForm(date, period, color, comment);               // шаг: заполнили форму «Про аренду» и нажали «Заказать»
        orderPage.clickYes();                                               // нажали «Да» в окне «Хотите оформить заказ?»

        // ПРОВЕРКА: окно «Заказ оформлен» появилось
        assertTrue(orderPage.isOrderSuccessVisible());
    }

    // ПОСЛЕ каждого запуска закрываем браузер
    @After
    public void tearDown() {
        driver.quit();
    }
}
