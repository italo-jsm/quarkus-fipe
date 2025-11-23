package com.italo.resources;

import com.italo.resources.request.LoadRequest;
import com.italo.service.BrandsService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

@ApplicationScoped
@Path("/brands")
public class BrandsResource {

    private final BrandsService brandsService;

    public BrandsResource(BrandsService brandsService) {
        this.brandsService = brandsService;
    }

    @POST
    @Path("/init")
    @Consumes(MediaType.APPLICATION_JSON)
    public String triggerInitialLoad(LoadRequest request) {
        brandsService.loadBrands(request.loadBrands());
        return "";
    }
}
