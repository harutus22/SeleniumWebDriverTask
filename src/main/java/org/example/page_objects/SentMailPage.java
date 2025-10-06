package org.example.page_objects;

import org.example.model.MessageContent;

public class SentMailPage extends AbstractMailListPage{

  public boolean containsMessage(MessageContent messageContent){
    return getMessage(messageContent) != null;
  }

  @Override
  public SentMailPage waitPageLoaded(){
    super.waitPageLoaded();
    return this;
  }
}
