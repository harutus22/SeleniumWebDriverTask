package org.example.page_objects;

import org.example.elements.YandexElement;

public class StartPage extends BasePage{

  private final YandexElement login = YandexElement.byId("header-login-button");

  public StartPage clickLoginButton(){
    login.clickElementWait();
    return this;
  }

  @Override
  public StartPage openPage(String url) {
    super.openPage(url);
    return this;
  }
}
