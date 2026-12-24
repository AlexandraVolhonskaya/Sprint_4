package ru.yandex.praktikum;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.praktikum.pages.MainPage;

import static org.junit.Assert.assertEquals;

//Параметризация как наклейка на Класс: «запускай меня по таблице данных»
@RunWith(Parameterized.class)
public class QuestionsTest {
    private WebDriver driver; // коробка для драйвера управления

    // КОРОБКИ ДЛЯ ОДНОЙ СТРОКИ ДАННЫХ (final — положили один раз, менять нельзя)
    private final int index;       // номер вопроса (счёт с 0)
    private final String expected; // ожидаемый текст ответа

    // КОНСТРУКТОР: JUnit сам берёт одну строку из таблицы и кладёт данные в коробки
    public QuestionsTest(int index, String expected) {
        this.index = index;
        this.expected = expected;
    }

    // ТАБЛИЦА ДАННЫХ: 8 строк = тест запустится 8 раз
    // каждая строка {номер вопроса, ожидаемый ответ}
    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][]{
                {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                {3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                {4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                {5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                {6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
                {7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."},
        };
    }

    // ПЕРЕД каждым запуском открываем браузер Chrome
    @Before
    public void setUp() {
        driver = new ChromeDriver();
    }

    // ТЕСТ: нажимаем вопрос с номером index и проверяем текст ответа
    @Test
    public void questionShowsCorrectAnswer() {
        MainPage mainPage = new MainPage(driver);      // создали справочник, отдали ему пульт
        mainPage.open();                               // открыли сайт
        mainPage.cookieConsent();                      // убрали плашку куки
        mainPage.clickQuestion(index);                 // нажали вопрос (номер из коробки index)
        String actual = mainPage.getAnswerText(index); // прочитали ответ

        // ПРОВЕРКА: ожидаемый текст (из коробки expected) == фактический
        assertEquals(expected, actual);
    }

    // ПОСЛЕ каждого запуска закрываем браузер
    @After
    public void tearDown() {
        driver.quit();
    }
}
