package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MtsMainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By blockTitle = By.cssSelector(".pay__wrapper h2");
    private final By partnerLogos = By.cssSelector(".pay__partners img");
    private final By detailsLink = By.linkText("Подробнее о сервисе");
    private final By phoneField = By.id("connection-phone");
    private final By sumField = By.id("connection-sum");
    private final By payByCardButton = By.xpath("//input[@id='connection-sum']/following::button[contains(@class,'button__outline')][1]");
    private final By paymentFrame = By.className("payment-widget-iframe");
    private final By payButtonInFrame = By.cssSelector("button.colored");

    public MtsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://www.mts.by/");
    }

    public String getBlockTitle() {
        return driver.findElement(blockTitle).getText().replace("\n", " ");
    }

    public List<WebElement> getPartnerLogos() {
        return driver.findElements(partnerLogos);
    }

    public void openDetails() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(detailsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", link);
        wait.until(ExpectedConditions.elementToBeClickable(detailsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void fillConnectionForm(String phone, String sum) {
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(sumField).sendKeys(sum);
    }

    public void clickPayByCard() {
        driver.findElement(payByCardButton).click();
    }

    public void waitForPaymentFrame() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(paymentFrame));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(payButtonInFrame, "Оплатить 10.00 BYN"));
    }

    public List<String> getPaymentFrameLines() {
        String text = driver.findElement(By.tagName("body")).getText();
        return new ArrayList<>(List.of(text.split("\n")));
    }

    public String getPayButtonText() {
        return driver.findElement(payButtonInFrame).getText();
    }
}