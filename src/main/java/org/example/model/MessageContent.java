package org.example.model;

import java.util.Objects;

public class MessageContent {
    private final String subject;
    private final String receiver;
    private final String message;

  public MessageContent(String subject, String receiver, String message) {
    this.subject = subject;
    this.receiver = receiver;
    this.message = message;
  }

  public String getSubject() {
    return subject;
  }

  public String getReceiver() {
    return receiver;
  }

  public String getMessage() {
    return message;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MessageContent that = (MessageContent) o;
    return Objects.equals(subject, that.subject) && Objects.equals(receiver,
        that.receiver) && Objects.equals(message, that.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(subject, receiver, message);
  }
}
