package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import io.qameta.allure.Step;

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
    private final By serviceHeader = By.cssSelector(".select__header");
    private final By serviceNow = By.cssSelector(".select__now");
    private final By formInputs = By.cssSelector(".pay__forms input");

    public MtsMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Open mts.by main page")
    public void open() {
        driver.get("https://www.mts.by/");
        try {
            WebElement cookie = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cookie.show")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].remove();", cookie);
        } catch (TimeoutException e) {
        }
    }

    @Step("Read block title")
    public String getBlockTitle() {
        return driver.findElement(blockTitle).getText().replace("\n", " ");
    }

    @Step("Read partner logos")
    public List<WebElement> getPartnerLogos() {
        return driver.findElements(partnerLogos);
    }

    @Step("Open More about service link")
    public void openDetails() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(detailsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", link);
        wait.until(ExpectedConditions.elementToBeClickable(detailsLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/help/"));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Fill connection form: phone {phone}, sum {sum}")
    public void fillConnectionForm(String phone, String sum) {
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(sumField).sendKeys(sum);
    }

    @Step("Click Bank card button")
    public void clickPayByCard() {
        driver.findElement(payByCardButton).click();
    }

    @Step("Wait for payment window")
    public void waitForPaymentFrame() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(paymentFrame));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(payButtonInFrame, "Оплатить 10.00 BYN"));
    }

    @Step("Read text lines of payment window")
    public List<String> getPaymentFrameLines() {
        String text = driver.findElement(By.tagName("body")).getText();
        return new ArrayList<>(List.of(text.split("\n")));
    }

    @Step("Read pay button text")
    public String getPayButtonText() {
        return driver.findElement(payButtonInFrame).getText();
    }

    @Step("Read card icons in payment window")
    public List<String> getCardIconSources() {
        List<WebElement> icons = wait.until(ExpectedConditions
                .visibilityOfAllElementsLocatedBy(By.cssSelector(".cards-brands__container img")));
        List<String> sources = new ArrayList<>();
        for (WebElement icon : icons) {
            sources.add(icon.getAttribute("src"));
        }
        return sources;
    }

    private List<WebElement> visibleInputs() {
        List<WebElement> result = new ArrayList<>();
        for (WebElement input : driver.findElements(formInputs)) {
            if (input.isDisplayed()) {
                result.add(input);
            }
        }
        return result;
    }

    @Step("Select service: {name}")
    public void selectService(String name) {
        String previous = driver.findElement(serviceNow).getText();
        List<WebElement> oldInputs = visibleInputs();
        WebElement header = wait.until(ExpectedConditions.elementToBeClickable(serviceHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", header);
        header.click();
        By option = By.xpath("//ul[contains(@class,'select__list')]//*[normalize-space(text())='" + name + "']");
        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(option));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", item);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(serviceNow, name));
        if (!previous.equals(name)) {
            wait.until(ExpectedConditions.invisibilityOfAllElements(oldInputs));
        }
        wait.until((ExpectedCondition<Boolean>) d -> visibleInputs().size() == 3);
    }

    @Step("Read placeholders of visible fields")
    public List<String> getVisiblePlaceholders() {
        List<String> result = new ArrayList<>();
        for (WebElement input : visibleInputs()) {
            result.add(input.getAttribute("placeholder"));
        }
        return result;
    }
}