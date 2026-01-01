package org.example;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    List<Product> products = new ArrayList<>();
    ProductDB db = new ProductDB();


    public void addProduct(Product p) {
//        products.add(p);
        db.save(p);

    }

    public List<Product> getAllProducts() {
//        return products;
        return db.getAll();
    }

    public Product findProduct(String name) {
//        for (Product p : products) {
//            if (p.getName().equals(name))
//                return p;
//        }
//        return null;
        return db.getProduct(name);
    }

    public ArrayList<String> findProductByPlace(String place) {
        ArrayList<String> productsByPlace = new ArrayList<>();
        for (Product p : products) {
            if (p.getPlace().equals(place))

                productsByPlace.add(p.getName());
        }
        return productsByPlace;

    }

    public List<Product> findProductOutOfWarrenty() {
        List<Product> outOfWarrantyProducts = new ArrayList<>();
        for (Product p : products) {
            if(p.getWarranty() < 2025)
                outOfWarrantyProducts.add(p);
        }
        return outOfWarrantyProducts;
    }

    public List<Product> findProductByText(String text) {
        String str = text.toLowerCase();
        List<Product> productByText = new ArrayList<>();

        for(Product p : products){
            String name = p.getName().toLowerCase();
            String type = p.getType().toLowerCase();
            String place = p.getPlace().toLowerCase();
            if(name.contains(str) || type.contains(str) ||  place.contains(str))
                productByText.add(p);
        }
        return productByText;

    }

    public List<Product> getProductByWarranty(int year) {
        return db.findProductsByWarranty(year);
    }
}
