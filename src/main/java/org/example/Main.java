package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ProductService service = new ProductService();

//        Product p1 = new Product("Type c", "cable", "Black Drawer", 2024);
//        Product p2 = new Product("Mac Studio", "computer", "white table", 2025);
//        service.addProduct(p1);
//        service.addProduct(p2);


//        service.addProduct(new Product("Type c", "cable", "Black Drawer", 2024));
//        service.addProduct(new Product("Mac Studio", "computer", "white table", 2025));
//        service.addProduct(new Product("Focusrite Mixer", "Audio System", "white table", 2025));
//        service.addProduct(new Product("Asus Vivobook", "Laptop", "Brown Drawer", 2021));
//        service.addProduct(new Product("Asus Rog", "Laptop", "Black table", 2021));
//        service.addProduct(new Product("Macbook Pro", "Laptop", "Brown Drawer", 2022));
//        service.addProduct(new Product(" Wacom Pad", "writing pad", "Black Drawer", 2020));
//        service.addProduct(new Product("Apple Keyboard", "keyboard", "white table", 2022));
//        service.addProduct(new Product("Logitech Keyboard", "keyboard", "Black table", 2024));
//        service.addProduct(new Product("HDMI Cable", "cable", "Black Drawer", 2024));
//        service.addProduct(new Product("Java Black Book", "cable", "shelf", 2024));
//        service.addProduct(new Product("Logi Mouse", "mouse", "Black Table", 2022));
//        service.addProduct(new Product("Apple Mouse", "mouse", "white table", 2022));
//        service.addProduct(new Product("Lenovo Mouse", "mouse", "Black Drawer", 2022));
//        service.addProduct(new Product("BlackBeast", "computer", "white table", 2024));

        System.out.println("Get all Products:");
        List<Product> products = service.getAllProducts();
        for (Product p : products) {
            System.out.println(p);
        }

        System.out.println("============================================");
        System.out.println("Find a Product:");

        Product product = service.findProduct("Apple Mouse");
        System.out.println(product);

        System.out.println("============================================");
        System.out.println("Get Product by Warranty:");

        List<Product> productsByWarranty = service.getProductByWarranty(2022);
        for (Product p : productsByWarranty) {
            System.out.println(p);
        }



//        System.out.println("=================================================");
//        System.out.println("List of Products on White Table:");
//
//        ArrayList<String> prod = service.findProductByPlace("white table");
//        for (String p : prod)
//            System.out.println(p);
//
//        System.out.println("==============================================");
//        System.out.println("List of Products Out Of Warrenty:");
//
//        List<Product> prod1 = service.findProductOutOfWarrenty();
//        for (Product p : prod1) {
//            System.out.println(p);
//        }
//
//        System.out.println("==============================================");
//        System.out.println("List of Products by Text:");
//
//        List<Product> prod2 = service.findProductByText("Black");
//        for (Product p : prod2) {
//            System.out.println(p);
//        }


    }


}