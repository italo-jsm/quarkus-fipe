package com.italo.messaging;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class WordProducer {

    @Channel("words-out") // nome do canal do application.properties
    Emitter<String> emitter;

    public void send(String word) {
        emitter.send(word);
        System.out.println("Sent: " + word);
    }
}
