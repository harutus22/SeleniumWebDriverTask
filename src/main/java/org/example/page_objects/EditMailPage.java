package org.example.page_objects;

import org.example.elements.YandexElement;

public class EditMailPage extends BasePage{
  private final YandexElement receiverInput = YandexElement.byId("compose-field-1");
  private final YandexElement subjectInput = YandexElement.byId("compose-field-subject-4");
  private final YandexElement messageInput = YandexElement.byXpath(
      "//div[@id='cke_1_contents']/div");
  private final YandexElement crossCloseMailButton = YandexElement.byXpath(
      "//div[starts-with(@class, 'HeaderButtons__root')]/button[3]");
  private final YandexElement sendButton = YandexElement.byXpath(
      "//div[contains(@class, 'ComposeSendButton-Text')]/ancestor::button");
  private final YandexElement sendNotification = YandexElement.byXpath(
      "//div[@role='alert' and @data-testid='statusline_root_container']");

  public EditMailPage insertReceiver(String receiver){
    receiverInput.sendKeysNoWait(receiver);
    return this;
  }

  public EditMailPage insertSubject(String subject){
    subjectInput.sendKeysNoWait(subject);
    return this;
  }

  public EditMailPage insertMessage(String message){
    messageInput.sendKeysNoWait(message);
    return this;
  }

  public void crossCloseButtonClick(){
    crossCloseMailButton.clickElementNoWait();
  }

  public void clickSendButton(){
    sendButton.clickElementWait();
  }

  public EditMailPage waitPageLoaded(){
    sendNotification.getElementVisibility();
    return this;
  }
}
