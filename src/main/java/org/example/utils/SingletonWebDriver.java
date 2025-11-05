package org.example.utils;

import static org.example.logger.LoggerManager.logMessage;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.model.BrowserModel;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SingletonWebDriver {

  private static final String BROWSER_TYPE = "browser";
  private static WebDriver webDriver;

  public static WebDriver getDriverInstance() {
    if (webDriver == null) {
      BrowserModel browserModel = BrowserModel.getTypeByName(System.getProperty(BROWSER_TYPE));
      switch (browserModel) {
        case CHROME:
          setUpDriver();
          break;
        case FIREFOX:
          setUpFirefoxDriver();
          break;
        case EDGE:
          setUpEdgeDriver();
          break;
        case NO_BROWSER:
          throw new IllegalArgumentException("No browser was provided");
      }
      logMessage("%s browser is chosen", browserModel.getDescription());
    }
    return webDriver;
  }

  public static void setUpFirefoxDriver() {
    WebDriverManager.firefoxdriver().setup();
    webDriver = new FirefoxDriver();
    webDriver.manage().window().maximize();
  }

  public static void setUpDriver() {
    WebDriverManager.chromedriver().setup();
    webDriver = new ChromeDriver();
    webDriver.manage().window().maximize();
  }

  public static void setUpEdgeDriver() {
    WebDriverManager.edgedriver().setup();
    webDriver = new EdgeDriver();
    webDriver.manage().window().maximize();
  }

  public static void closeDriver() {
    if (webDriver != null) {
      webDriver.close();
      logMessage("Closing browser");
    }
  }
}
