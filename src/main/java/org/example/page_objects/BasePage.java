package org.example.page_objects;

import static org.example.logger.LoggerManager.logMessage;

import org.example.utils.SingletonWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {

  private static WebDriver driver = SingletonWebDriver.getDriverInstance();

  public WebElement findElementNoWait(By locator){
    return driver.findElement(locator);
  }

  public BasePage openPage(String url){
    logMessage("Opening page: %s", url);
    driver.get(url);
    return this;
  }

  public void closeDriver(){
      SingletonWebDriver.closeDriver();
  }
}
