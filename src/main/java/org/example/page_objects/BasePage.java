package org.example.page_objects;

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
    driver.get(url);
    return this;
  }

  public void closeDriver(){
    if (driver != null)
      SingletonWebDriver.closeDriver();
  }
}
