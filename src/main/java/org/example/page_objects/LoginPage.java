package org.example.page_objects;

import org.example.elements.YandexElement;

public class LoginPage{

  private final YandexElement usernameInput = YandexElement.byXpath(
      "//input[@data-t='field:input-login']");
  private final YandexElement passwordInput = YandexElement.byXpath(
      "//input[@data-t='field:input-passwd']");
  private final YandexElement loginButton = YandexElement.byXpath("//button[@data-t='button:action:passp:sign-in']");
  private final YandexElement nextButton = YandexElement.byXpath("//button[@data-t='button:action:passp:sign-in']");

  public LoginPage insertUsername(String username){
    usernameInput.sendKeysWait(username);
    return this;
  }

  public LoginPage insertPassword(String password){
    passwordInput.sendKeysWait(password);
    return this;
  }

  public LoginPage clickLoginButton(){
    loginButton.clickElementNoWait();
    return this;
  }

  public MainPage clickNextToOpenMailPage(){
    nextButton.clickElementNoWait();
    return new MainPage();
  }

  public LoginPage waitPageLoaded(){
    usernameInput.getElementVisibility();
    return this;
  }
}
