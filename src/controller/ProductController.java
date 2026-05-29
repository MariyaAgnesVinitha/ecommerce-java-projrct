package controller;

import model.Product;

public class ProductController {

    private Product product;

    public ProductController(Product product) {

        this.product = product;
    }

    public int getPrice() {

        return product.getPrice();
    }
}