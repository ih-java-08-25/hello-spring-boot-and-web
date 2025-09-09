package com.ironhack.hellospringbootandweb.service;

import com.ironhack.hellospringbootandweb.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {

    // to fake our DB, it's saved in MEMORY
    private final ArrayList<Product> products = new ArrayList<>();

    public ProductService() {
        // to fill my product arrayList
        products.add(new Product(1, "Coffee", 1.5));
        products.add(new Product(2, "Mouse", 7.99));
        products.add(new Product(3, "Tulip", 5.05));
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public Product getFirstProduct(){
        // return products.get(0);
        return products.getFirst();
    }
}
