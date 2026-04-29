package com.assignment.productmgmt.comparator;

import java.util.Comparator;
import com.assignment.productmgmt.model.Product;

public class RatingComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        return Double.compare(p2.getRating(), p1.getRating());
    }
}