package org.example.listeners;

import static org.example.logger.LoggerManager.logMessage;

import org.example.utils.SingletonWebDriver;
import org.testng.IClassListener;
import org.testng.ITestClass;

public class OpenCloseBrowserListener implements IClassListener {

  @Override
  public void onBeforeClass(ITestClass testClass) {
    logMessage("Opening browser");
    SingletonWebDriver.getDriverInstance();
  }

  @Override
  public void onAfterClass(ITestClass testClass) {
    logMessage("Closing browser");
    SingletonWebDriver.closeDriver();
  }
}
