package org.example.logger;

import static org.example.logger.Log.*;

import java.io.File;

public class LoggerManager {

  private static final String role = System.getProperty("log");
  private static final String DEBUG = "debug";
  private static final String ACTION = "action";

  public static void logMessage(String message) {
    if (role.equals(ACTION))
      logInfoMessage(message);
    else if (role.equals(DEBUG))
      logDebugMessage(message);
    else
      logTraceMessage(message);
  }

  public static void logMessage(String msg, Object... params) {
    if (role.equals(ACTION))
      logInfoMessage(msg, params);
    else if (role.equals(DEBUG))
      logDebugMessage(msg, params);
    else
      logTraceMessage(msg, params);
  }

  public static void logMessage(File file, String message) {
    if (role.equals(ACTION))
      logInfoMessage(file, message);
    else if (role.equals(DEBUG))
      logDebugMessage(file, message);
    else
      logTraceMessage(file, message);
  }
}
