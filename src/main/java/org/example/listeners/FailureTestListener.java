package org.example.listeners;

import static org.example.logger.LoggerManager.logMessage;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.example.utils.SingletonWebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class FailureTestListener implements ITestListener {
  @Override
  public void onTestFailure(ITestResult result) {
    WebDriver driver = SingletonWebDriver.getDriverInstance();
    if (driver != null) {
      File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
      String screenshotName = result.getName() + "_" + System.currentTimeMillis();
      try {
        FileUtils.copyFile(screenshotFile, new File("screenshots/" + screenshotName + ".png"));
        logMessage(screenshotFile, result.getThrowable().getMessage());
      } catch (IOException e) {
        logMessage(e.getMessage());
        e.printStackTrace();
      }
    }
  }
}
