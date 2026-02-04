package org.example;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class PojoClassListener {

    @EventListener
    public void handleEvent(PojoEvent event) {
        System.out.println("POJO event is being handled...");
    }
}
