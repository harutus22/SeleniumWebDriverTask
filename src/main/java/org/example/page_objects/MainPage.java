package org.example.page_objects;

import org.example.elements.YandexElement;

public class MainPage extends BasePage{

    private final String REFERENCE_PATTERN = "//a[@href='#%s']";

    private final YandexElement composeNewMail = YandexElement.byXpath(REFERENCE_PATTERN, "compose");
    private final YandexElement draftMailLink = YandexElement.byXpath(REFERENCE_PATTERN, "draft");
    private final YandexElement sentMailLink = YandexElement.byXpath(REFERENCE_PATTERN, "sent");
    private final YandexElement accountButton = YandexElement.byXpath("//button[@class='UserID-Account']");
    private final YandexElement exitButton = YandexElement.byXpath("//div[substring("
        + "@class, string-length(@class) - string-length('logout-action') + 1) = 'logout-action']/a");


    public EditMailPage clickComposeNewMailButton(){
      composeNewMail.clickElementWait();
      return new EditMailPage();
    }

    public DraftMailPage clickDraftMailLink(){
        draftMailLink.clickElementWait();
        return new DraftMailPage();
    }

    public MainPage clickSentMailLink(){
        sentMailLink.clickElementWait();
        return this;
    }

    public MainPage clickAccountIcon(){
        accountButton.clickElementWait();
        return this;
    }

    public LoginPage clickExitAccountButton(){
        exitButton.clickElementWait();
        return new LoginPage();
    }

    public Boolean isPageLoaded(){
        return accountButton.getElementVisibility();
    }
}
