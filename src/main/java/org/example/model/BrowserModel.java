package org.example.model;

public enum BrowserModel {

  CHROME("chrome"),
  FIREFOX("firefox"),
  EDGE("edge"),
  NO_BROWSER("no_browser");

  private final String description;

  BrowserModel(String description) {
    this.description = description;
  }

  public String getDescription() {
    return description;
  }

  @Override
  public String toString() {
    return description;
  }

  public static BrowserModel getTypeByName(String name){
    for(BrowserModel model: BrowserModel.values()){
      if (model.getDescription().equals(name)){
        return model;
      }
    }
    return NO_BROWSER;
  }
}
