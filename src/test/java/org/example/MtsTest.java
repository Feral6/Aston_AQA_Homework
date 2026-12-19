package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {

    private WebDriver driver;
    private MtsMainPage page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new MtsMainPage(driver);
        page.open();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void blockTitle() {
        assertEquals("ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ", page.getBlockTitle());
    }

    @Test
    void logos() {
        List<String> alts = new ArrayList<>();
        for (WebElement logo : page.getPartnerLogos()) {
            assertTrue(logo.isDisplayed());
            alts.add(logo.getAttribute("alt"));
        }
        assertEquals(List.of("Visa", "MasterCard", "Белкарт", "КРОК"), alts);
    }

    @Test
    void detailsLink() {
        page.openDetails();
        assertEquals("https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/", page.getCurrentUrl());
    }

    @Test
    void paymentWindow() {
        page.fillConnectionForm("297777777", "10");
        page.clickPayByCard();
        page.waitForPaymentFrame();

        List<String> lines = page.getPaymentFrameLines();
        assertTrue(lines.contains("10.00 BYN"));
        assertTrue(lines.contains("Оплата: Услуги связи Номер:375297777777"));
        for (String label : List.of("Номер карты", "Срок действия", "CVC", "Имя и фамилия на карте")) {
            assertTrue(lines.contains(label));
        }
        assertEquals("Оплатить 10.00 BYN", page.getPayButtonText());
    }

    @Test
    void paymentIcons() {
        page.fillConnectionForm("297777777", "10");
        page.clickPayByCard();
        page.waitForPaymentFrame();

        List<String> icons = page.getCardIconSources();

        assertTrue(icons.stream().anyMatch(s -> s.contains("visa-system.svg")), "Нет иконки Visa");
        assertTrue(icons.stream().anyMatch(s -> s.contains("mastercard-system.svg")), "Нет иконки Mastercard");
        assertTrue(icons.stream().anyMatch(s -> s.contains("belkart-system.svg")), "Нет иконки Белкарт");
    }

        @Test
        void placeholdersConnection() {
            page.selectService("Услуги связи");
            assertEquals(List.of("Номер телефона", "Сумма", "E-mail для отправки чека"), page.getVisiblePlaceholders());
        }

        @Test
        void placeholdersInternet() {
            page.selectService("Домашний интернет");
            assertEquals(List.of("Номер абонента", "Сумма", "E-mail для отправки чека"), page.getVisiblePlaceholders());
        }

        @Test
        void placeholdersInstalment() {
            page.selectService("Рассрочка");
            assertEquals(List.of("Номер счета на 44", "Сумма", "E-mail для отправки чека"), page.getVisiblePlaceholders());
        }

        @Test
        void placeholdersArrears() {
            page.selectService("Задолженность");
            assertEquals(List.of("Номер счета на 2073", "Сумма", "E-mail для отправки чека"), page.getVisiblePlaceholders());
        }
}