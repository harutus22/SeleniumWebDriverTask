package org.example.page_objects;

import org.example.model.MessageContent;

public class DraftMailPage extends AbstractMailListPage{

  public boolean containsMessage(MessageContent messageContent){
    return getMessage(messageContent) != null;
  }

  @Override
  public DraftMailPage waitPageLoaded(){
    super.waitPageLoaded();
    return this;
  }
}
