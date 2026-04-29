package com.assignment.productmgmt.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.assignment.productmgmt.comparator.NameComparator;
import com.assignment.productmgmt.comparator.PriceComparator;
import com.assignment.productmgmt.comparator.RatingComparator;
import com.assignment.productmgmt.model.Product;

public class ProductService {

    private List<Product> productList = new ArrayList<Product>();

    public void addProducts() {
        productList.add(new Product(1, "Phone", 10000, 4.5, "Electronics"));
        productList.add(new Product(2, "Laptop", 80000, 4.8, "Electronics"));
        productList.add(new Product(3, "Shoes", 2000, 4.2, "Fashion"));
        productList.add(new Product(4, "Watch", 5000, 3.9, "Accessories"));
        productList.add(new Product(5, "Headphones", 1500, 4.1, "Electronics"));
        productList.add(new Product(1, "Phone Dup", 10000, 4.5, "Electronics"));
        productList.add(new Product(6, "T-Shirt", 700, 3.5, "Fashion"));
        productList.add(new Product(7, "Tablet", 30000, 4.6, "Electronics"));
        productList.add(new Product(8, "Bag", 1200, 4.0, "Accessories"));
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void printProducts(String title, List<Product> list) {
        System.out.println();
        System.out.println("--- " + title + " ---");
        System.out.println("ID | Name       | Price | Rating | Category");

        for (Product p : list) {
            System.out.printf("%-2d | %-10s | %-5.0f | %-6.1f | %s\n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getRating(),
                    p.getCategory());
        }

        System.out.println("------------------------------------------------------------");
    }

    public List<Product> removeDuplicates() {
        Set<Product> productSet = new LinkedHashSet<Product>(productList);
        List<Product> uniqueList = new ArrayList<Product>(productSet);
        return uniqueList;
    }

    public void sortByPrice(List<Product> list) {
        Collections.sort(list);
    }

    public void sortByRating(List<Product> list) {
        Collections.sort(list, new RatingComparator());
    }

    public void sortByName(List<Product> list) {
        Collections.sort(list, new NameComparator());
    }

    public void sortByPriceThenRating(List<Product> list) {
        Collections.sort(list, new PriceComparator());
    }

    public List<Product> filterByPrice(double price) {
        List<Product> result = new ArrayList<Product>();
        List<Product> list = removeDuplicates();

        for (Product p : list) {
            if (p.getPrice() > price) {
                result.add(p);
            }
        }

        return result;
    }

    public List<Product> filterByRating(double rating) {
        List<Product> result = new ArrayList<Product>();
        List<Product> list = removeDuplicates();

        for (Product p : list) {
            if (p.getRating() > rating) {
                result.add(p);
            }
        }

        return result;
    }

    public List<Product> filterByCategory(String category) {
        List<Product> result = new ArrayList<Product>();
        List<Product> list = removeDuplicates();

        for (Product p : list) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }

        return result;
    }

    public Product getHighestPricedProduct() {
        List<Product> list = removeDuplicates();

        Product highest = list.get(0);

        for (Product p : list) {
            if (p.getPrice() > highest.getPrice()) {
                highest = p;
            }
        }

        return highest;
    }

    public Product getLowestRatedProduct() {
        List<Product> list = removeDuplicates();

        Product lowest = list.get(0);

        for (Product p : list) {
            if (p.getRating() < lowest.getRating()) {
                lowest = p;
            }
        }

        return lowest;
    }

    public Map<String, List<Product>> groupByCategory() {
        Map<String, List<Product>> map = new LinkedHashMap<String, List<Product>>();
        List<Product> list = removeDuplicates();

        for (Product p : list) {
            String category = p.getCategory();

            if (!map.containsKey(category)) {
                map.put(category, new ArrayList<Product>());
            }

            map.get(category).add(p);
        }

        return map;
    }
}