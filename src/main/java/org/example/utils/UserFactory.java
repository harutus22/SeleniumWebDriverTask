package org.example.utils;

import java.nio.charset.StandardCharsets;
import java.util.ResourceBundle;
import org.example.model.User;

public class UserFactory {
  private static final String LOGIN = "username";
  private static final String PASSWORD = "password";
  private static final String PASSWORD2 = "password2";
  private static final String USER_CREDENTIALS = "user_credentials";

  private static ResourceBundle resourceBundle = getEnvironmentPropertiesFilePath();

  private static ResourceBundle getEnvironmentPropertiesFilePath() {
    return ResourceBundle.getBundle(USER_CREDENTIALS);
  }

  public static String getValueOf(String key) {
    String bundleValue = resourceBundle.getString(key);
    return new String(bundleValue.getBytes(StandardCharsets.UTF_8));
  }

  public static User getUserCredentials() {
    return new User(UserFactory.getValueOf(LOGIN),
        UserFactory.getValueOf(PASSWORD));
  }
}
