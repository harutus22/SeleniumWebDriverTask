package org.example.elements;

import static org.example.logger.LoggerManager.logMessage;

import java.time.Duration;
import org.example.utils.SingletonWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YandexElement {

  public static final int DEFAULT_TIME_OUT_IN_SECONDS = 15;

  private final By by;
  private final WebDriver webDriver = SingletonWebDriver.getDriverInstance();

  public YandexElement(By by) {
    this.by = by;
  }

  public By getLocator() {
    return by;
  }

  public static YandexElement byXpath(String pattern, Object... params) {
    String locator = String.format(pattern, params);
    logMessage("Searching locator by path: %s", locator);
    return new YandexElement(By.xpath(locator));
  }

  public static YandexElement byId(String pattern) {
    logMessage("Searching locator by id: %s", pattern);
    return new YandexElement(By.id(pattern));
  }

  public YandexElement clickElementNoWait() {
    logMessage("Clicking element by locator: %s", by.toString());
    webDriver.findElement(by).click();
    return this;
  }

  public YandexElement clickElementWait() {
    logMessage("Clicking element by locator: '%s', with timeout: %d", by.toString(),
        DEFAULT_TIME_OUT_IN_SECONDS);
    new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.visibilityOfElementLocated(by)).click();
    return this;
  }

  public YandexElement sendKeysNoWait(String pattern) {
    logMessage("Text sent: '%s', to locator: '%s'", pattern, by.toString());
    webDriver.findElement(by).sendKeys(pattern);
    return this;
  }

  public YandexElement sendKeysWait(String pattern) {
    logMessage("Text sent: '%s', to locator: '%s', with timeout: %d", pattern,
        by.toString(), DEFAULT_TIME_OUT_IN_SECONDS);
    new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.visibilityOfElementLocated(by)).sendKeys(pattern);
    return this;
  }

  public int getSizeOfChildrenListWait() {
    logMessage("Child elements by locator: '%s'", by.toString());
    return new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.presenceOfAllElementsLocatedBy(by)).size();
  }

  public String getChildElementText(By childPattern) {
    logMessage("Child element by locator: '%s'", by.toString());
    return new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.presenceOfElementLocated(childPattern)).getText();
  }

  public boolean getElementVisibility() {
    logMessage("Child element visibility by locator: '%s'", by.toString());
    return new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
  }
}
