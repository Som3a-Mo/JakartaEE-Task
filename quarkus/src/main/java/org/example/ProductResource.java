package org.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.*;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {
    private static final List<Product> products = new ArrayList<>();
    private static int idCounter = 1;

    @GET
    public List<Product> list() {
        return products;
    }

    @GET
    @Path("/{id}")
    public Product get(@PathParam("id") int id) {
        return products.get(id);
    }

    @POST
    public Product add(Product p) {
        p.id = idCounter++;
        products.add(p);
        return p;
    }

    @PUT
    @Path("/{id}")
    public Product update(@PathParam("id") int id, Product updated) {
        for (Product p : products) {
            if (p.id == id) {
                p.name = updated.name;
                p.price = updated.price;
                return p;
            }
        }
        return null;
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") int id) {
        products.removeIf(p -> p.id == id);
    }
}
