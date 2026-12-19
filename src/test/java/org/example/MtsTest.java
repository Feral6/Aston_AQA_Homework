package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.mts.by/");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void blockTitle() {
        WebElement title = driver.findElement(By.cssSelector(".pay__wrapper h2"));
        String actual = title.getText().replace("\n", " ");
        assertEquals("ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ", actual);
    }

    @Test
    void logos() {
        List<WebElement> logos = driver.findElements(By.cssSelector(".pay__partners img"));
        List<String> altTexts = new ArrayList<>();
        for (WebElement logo : logos) {
            assertTrue(logo.isDisplayed());
            altTexts.add(logo.getAttribute("alt"));
        }
        assertEquals(List.of("Visa", "MasterCard", "Белкарт", "КРОК"), altTexts);
    }

    @Test
    void detailsLink() {
        driver.findElement(By.linkText("Подробнее о сервисе")).click();
        assertEquals("https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/", driver.getCurrentUrl());
    }

    @Test
    void paymentWindow() {
        driver.findElement(By.id("connection-phone")).sendKeys("297777777");
        driver.findElement(By.id("connection-sum")).sendKeys("10");
        driver.findElement(By.xpath("//input[@id='connection-sum']/following::button[contains(@class,'button__outline')][1]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("payment-widget-iframe")));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("button.colored"), "Оплатить 10.00 BYN"));

        List<String> lines = List.of(driver.findElement(By.tagName("body")).getText().split("\n"));
        assertTrue(lines.contains("10.00 BYN"));
        assertTrue(lines.contains("Оплата: Услуги связи Номер:375297777777"));
        for (String label : List.of("Номер карты", "Срок действия", "CVC", "Имя и фамилия на карте")) {
            assertTrue(lines.contains(label), label);
        }
        assertEquals("Оплатить 10.00 BYN", driver.findElement(By.cssSelector("button.colored")).getText());
    }
}