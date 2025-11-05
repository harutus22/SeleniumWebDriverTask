package org.example.utils;

import java.nio.charset.StandardCharsets;
import java.util.ResourceBundle;
import org.example.model.User;

public class EnvironmentFactory {
  private static final String ENVIRONMENT = "env";
  private static final String QA_ENV = "qa";
  private static final String STAGE_ENV = "stage";
  private static final String URL = "base_url";

  private static ResourceBundle resourceBundle = getEnvironmentPropertiesFilePath();

  private static ResourceBundle getEnvironmentPropertiesFilePath() {
    String environment = System.getProperty(ENVIRONMENT, QA_ENV);
    String properties;
    if (environment.equals(QA_ENV))
      properties = QA_ENV + "_environment";
    else
      properties = STAGE_ENV + "_environment";
    return ResourceBundle.getBundle(properties);
  }

  public static String getValueOf(String key) {
    String bundleValue = resourceBundle.getString(key);
    return new String(bundleValue.getBytes(StandardCharsets.UTF_8));
  }

  public static String getUrl() {
    return EnvironmentFactory.getValueOf(URL);
  }
}
