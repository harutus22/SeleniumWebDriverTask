package org.example.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingletonWebDriver {

  private static WebDriver webDriver;

  public static WebDriver getDriverInstance() {
    if (webDriver == null) {
      setUpDriver();
    }
    return webDriver;
  }

  public static void setUpDriver() {
    WebDriverManager.chromedriver().setup();
    webDriver = new ChromeDriver();
    webDriver.manage().window().maximize();
  }

  public static void closeDriver() {
    if (webDriver != null) {
      webDriver.close();
    }
  }
}
