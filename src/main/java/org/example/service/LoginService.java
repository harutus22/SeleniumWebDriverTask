package org.example.service;

import org.example.model.User;
import org.example.page_objects.StartPage;
import org.example.page_objects.LoginPage;
import org.example.page_objects.MainPage;

public class LoginService {

  private final String URL = "https://360.yandex.com/mail/";

  public MainPage loginWithCredentials(User user){
    new StartPage().openPage(URL).clickLoginButton();
    return new LoginPage()
        .waitPageLoaded()
        .insertUsername(user.getUsername())
        .clickLoginButton()
        .waitPageLoaded()
        .insertPassword(user.getPassword())
        .clickNextToOpenMailPage();
  }
}
