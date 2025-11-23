package com.italo.messaging;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class WordConsumer {

    @Incoming("words-in") // nome do canal do application.properties
    public void consume(String word) {
        System.out.println("Received: " + word);
    }
}
