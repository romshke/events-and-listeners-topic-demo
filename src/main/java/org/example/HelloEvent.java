package org.example;

import org.springframework.context.ApplicationEvent;

public class HelloEvent extends ApplicationEvent {

    private final String message;

    public HelloEvent(Object source, String message) {
        super(source);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
