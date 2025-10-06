package org.example;

import org.example.page_objects.DraftMailPage;
import org.example.page_objects.EditMailPage;
import org.example.page_objects.MainPage;
import org.example.page_objects.SentMailPage;
import org.example.service.LoginService;
import org.example.model.MessageContent;
import org.example.utils.UserFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class YandexTest {

  private MainPage mainPage;
  private final MessageContent messageContent = new MessageContent(
      "some subject", "someone@mail.ru", "some long message");
  private EditMailPage editMailPage;
  private DraftMailPage draftMailPage;

  @BeforeClass
  public void setUp() {
    mainPage = new LoginService()
        .loginWithCredentials(UserFactory.getUserCredentials());
    editMailPage = new EditMailPage();
  }

  @Test(priority = 1)
  public void checkIsLoggedIn() {
    assertTrue(mainPage.isPageLoaded(), "Main Page have not been loaded");
  }

  @Test(priority = 2)
  public void checkDraftMessageCreated() {
    editMailPage = mainPage.clickComposeNewMailButton();
    editMailPage.waitPageLoaded().insertReceiver(messageContent.getReceiver())
        .insertSubject(messageContent.getSubject())
        .insertMessage(messageContent.getMessage())
        .crossCloseButtonClick();
    draftMailPage = mainPage.clickDraftMailLink();
    boolean isMessageSame = new DraftMailPage().waitPageLoaded().
        containsMessage(messageContent);
    assertTrue(isMessageSame,
        "Expected message is in draft folder was not found!");
  }

  @Test(priority = 3)
  public void mailSent() {
    draftMailPage.clickDraftMessage(messageContent);
    editMailPage.waitPageLoaded().clickSendButton();
    mainPage.clickDraftMailLink();
    boolean isMessageSame = draftMailPage.containsMessage(messageContent);
    assertFalse(isMessageSame, "Expected message is in draft folder was found!");
  }

  @Test(priority = 4)
  public void verifyMailInSentFolder() {
    mainPage.clickSentMailLink();
    boolean isMessageSame = new SentMailPage().containsMessage(messageContent);
    assertTrue(isMessageSame, "Expected message in sent folder was not found!");
  }

  @AfterClass
  public void close() {
    mainPage.clickAccountIcon().clickExitAccountButton();
    mainPage.closeDriver();
  }
}
