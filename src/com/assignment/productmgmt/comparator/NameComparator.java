package com.assignment.productmgmt.comparator;

import java.util.Comparator;
import com.assignment.productmgmt.model.Product;

public class NameComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        return p1.getName().compareTo(p2.getName());
    }
}