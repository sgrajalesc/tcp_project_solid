package org.checho.bussiness;

public class SimpleNameProcessor implements IMessageProcessor{
    @Override
    public String process(String message) {
        return "Message: %s".formatted(message);
    }
}
