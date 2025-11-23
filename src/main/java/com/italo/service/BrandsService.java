package com.italo.service;

import com.italo.external.FipeClient;
import com.italo.messaging.WordProducer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class BrandsService {

    @RestClient
    private FipeClient fipeClient;

    @Inject
    WordProducer producer;

    public void loadBrands(boolean loadBrands){
        String s = fipeClient.getBrands();
        producer.send(s);
        System.out.println();
    }
}
