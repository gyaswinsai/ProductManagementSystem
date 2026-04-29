package com.assignment.productmgmt.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.assignment.productmgmt.model.Product;
import com.assignment.productmgmt.service.ProductService;

public class MainApp {

    public static void main(String[] args) {

        ProductService service = new ProductService();

        service.addProducts();

        System.out.println("================= PRODUCT MANAGEMENT SYSTEM =================");

        service.printProducts("Original Product List", service.getProductList());

        List<Product> uniqueProducts = service.removeDuplicates();
        service.printProducts("After Removing Duplicates by ID", uniqueProducts);

        List<Product> priceList = new ArrayList<Product>(uniqueProducts);
        service.sortByPrice(priceList);

        System.out.println();
        System.out.println("--- Sorted by Price Ascending ---");
        for (Product p : priceList) {
            System.out.printf("%-10s | %.0f\n", p.getName(), p.getPrice());
        }
        System.out.println("------------------------------------------------------------");

        List<Product> ratingList = new ArrayList<Product>(uniqueProducts);
        service.sortByRating(ratingList);

        System.out.println();
        System.out.println("--- Sorted by Rating Descending ---");
        for (Product p : ratingList) {
            System.out.printf("%-10s | %.1f\n", p.getName(), p.getRating());
        }
        System.out.println("------------------------------------------------------------");

        List<Product> nameList = new ArrayList<Product>(uniqueProducts);
        service.sortByName(nameList);

        System.out.println();
        System.out.println("--- Sorted by Name Alphabetical ---");
        for (Product p : nameList) {
            System.out.println(p.getName());
        }
        System.out.println("------------------------------------------------------------");

        List<Product> priceThenRatingList = new ArrayList<Product>(uniqueProducts);
        service.sortByPriceThenRating(priceThenRatingList);

        System.out.println();
        System.out.println("--- Sorted by Price Then Rating ---");
        for (Product p : priceThenRatingList) {
            System.out.printf("%-10s | %.0f | %.1f\n",
                    p.getName(), p.getPrice(), p.getRating());
        }
        System.out.println("------------------------------------------------------------");

        System.out.println();
        System.out.println("--- Filter: Price > 5000 ---");
        for (Product p : service.filterByPrice(5000)) {
            System.out.println(p.getName());
        }

        System.out.println();
        System.out.println("--- Filter: Rating > 4 ---");
        for (Product p : service.filterByRating(4)) {
            System.out.println(p.getName());
        }

        System.out.println();
        System.out.println("--- Filter: Category = Electronics ---");
        for (Product p : service.filterByCategory("Electronics")) {
            System.out.println(p.getName());
        }

        Product highest = service.getHighestPricedProduct();

        System.out.println();
        System.out.println("--- Highest Priced Product ---");
        System.out.printf("%s | %.0f\n", highest.getName(), highest.getPrice());

        Product lowest = service.getLowestRatedProduct();

        System.out.println();
        System.out.println("--- Lowest Rated Product ---");
        System.out.printf("%s | %.1f\n", lowest.getName(), lowest.getRating());

        System.out.println();
        System.out.println("--- Grouped by Category ---");

        Map<String, List<Product>> groupedProducts = service.groupByCategory();

        for (String category : groupedProducts.keySet()) {
            System.out.print(category + " : [");

            List<Product> products = groupedProducts.get(category);

            for (int i = 0; i < products.size(); i++) {
                System.out.print(products.get(i).getName());

                if (i < products.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }

        System.out.println("============================================================");
    }
}