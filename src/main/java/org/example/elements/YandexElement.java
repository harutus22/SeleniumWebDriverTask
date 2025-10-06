package org.example.elements;

import java.time.Duration;
import org.example.utils.SingletonWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YandexElement {

  public static final int DEFAULT_TIME_OUT_IN_SECONDS = 15;

  private final By by;
  private final WebDriver webDriver = SingletonWebDriver.getDriverInstance();

  public YandexElement(By by){
    this.by = by;
  }

  public By getLocator(){
    return by;
  }

  public static YandexElement byXpath(String pattern, Object...params){
    String locator = String.format(pattern, params);
    return new YandexElement(By.xpath(locator));
  }

  public static YandexElement byId(String pattern){
    return new YandexElement(By.id(pattern));
  }

  public YandexElement clickElementNoWait(){
    webDriver.findElement(by).click();
    return this;
  }

  public YandexElement clickElementWait(){
    new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.visibilityOfElementLocated(by)).click();
    return this;
  }

  public YandexElement sendKeysNoWait(String pattern){
    webDriver.findElement(by).sendKeys(pattern);
    return this;
  }

  public YandexElement sendKeysWait(String pattern){
    new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.visibilityOfElementLocated(by)).sendKeys(pattern);
    return this;
  }

  public int getSizeOfChildrenListWait(){
    return new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.presenceOfAllElementsLocatedBy(by)).size();
  }

  public String getChildElementText(By childPattern){
    return new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.presenceOfElementLocated(childPattern)).getText();
  }

  public boolean getElementVisibility(){
    return new WebDriverWait(webDriver, Duration.ofSeconds(DEFAULT_TIME_OUT_IN_SECONDS))
        .until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
  }
}
