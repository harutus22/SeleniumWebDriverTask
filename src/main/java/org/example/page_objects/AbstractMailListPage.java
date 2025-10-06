package org.example.page_objects;

import org.example.model.MessageContent;
import org.example.elements.YandexElement;

public abstract class AbstractMailListPage extends BasePage {

  private final static String MESSAGE_CONTENT_PATTERN = "//div[@data-testid='%s']/span";
  private final static String MESSAGE_LIST_PATTERN = "//div[@data-testid='messages-list_container' "
      + "and @role='list']";
  private final static String MESSAGE_ITEM_BY_INDEX_PATTERN = MESSAGE_LIST_PATTERN + "/div[%d]";

  private final YandexElement messageSubject = YandexElement.byXpath(MESSAGE_CONTENT_PATTERN,
      "messages-list_subject");
  private final YandexElement messageReceiver = YandexElement.byXpath(MESSAGE_CONTENT_PATTERN,
      "message-common_sender-name");
  private final YandexElement messageBody = YandexElement.byXpath(MESSAGE_CONTENT_PATTERN,
      "messages-list-firstline_root");
  private final YandexElement draftList = YandexElement.byXpath(MESSAGE_LIST_PATTERN);
  private final YandexElement draftListSize = YandexElement.byXpath(
      "//a[@data-testid='messages-list_message-item_link']");

  protected YandexElement getMessage(MessageContent message) {
    int messageListSize = draftListSize.getSizeOfChildrenListWait();
    for (int i = 0; i < messageListSize; i++) {
      YandexElement element = YandexElement.byXpath(MESSAGE_ITEM_BY_INDEX_PATTERN, i + 1);
      MessageContent expectedMessage = getMessageContent(element);
      if (message.equals(expectedMessage)) {
        return element;
      }
    }
    return null;
  }

  private MessageContent getMessageContent(YandexElement element) {
    String subject = element.getChildElementText(messageSubject.getLocator());
    String receiver = element.getChildElementText(messageReceiver.getLocator());
    String body = element.getChildElementText(messageBody.getLocator());
    return new MessageContent(subject, receiver, body);
  }

  public void clickDraftMessage(MessageContent message) {
    YandexElement expectedMessage = getMessage(message);
    if (expectedMessage != null) {
      expectedMessage.clickElementWait();
    }
  }

  public AbstractMailListPage waitPageLoaded() {
    messageSubject.getElementVisibility();
    return this;
  }
}
