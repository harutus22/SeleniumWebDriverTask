package org.example.logger;

import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log {
  private static final Logger LOGGER = LogManager.getLogger("Yandex_logger");

  public static void logInfoMessage(String message) {
    LOGGER.info(message);
  }

  public static void logInfoMessage(String msg, Object... params) {
    LOGGER.info(String.format(msg, params));
  }

  public static void logInfoMessage(File file, String message) {
    LOGGER.info("Error Evidence-{}#{}", file.getAbsolutePath(), message);
  }

  public static void logDebugMessage(String message) {
    LOGGER.debug(message);
  }

  public static void logDebugMessage(String msg, Object... params) {
    LOGGER.debug(String.format(msg, params));
  }

  public static void logDebugMessage(File file, String message) {
    LOGGER.debug("Error Evidence-{}#{}", file.getAbsolutePath(), message);
  }

  public static void logTraceMessage(String message) {
    LOGGER.trace(message);
  }

  public static void logTraceMessage(String msg, Object... params) {
    LOGGER.trace(String.format(msg, params));
  }

  public static void logTraceMessage(File file, String message) {
    LOGGER.trace("Error Evidence-{}#{}", file.getAbsolutePath(), message);
  }
}
