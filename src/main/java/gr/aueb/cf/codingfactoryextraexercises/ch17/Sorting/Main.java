package gr.aueb.cf.codingfactoryextraexercises.ch17.Sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(List.of(
                new Product("Apples", 12.7, 40),
                new Product ("Oranges", 8.5, 40),
                new Product("Milk", 2.7, 100),
                new Product("Apples", 22.3, 120)
        ));

        products.sort(Comparator.naturalOrder()); //needs Comparable interface
        products.forEach(System.out::println);
        //products.forEach(p-> System.out.println(p));

        products.sort(Comparator.comparing(Product::getPrice));
        products.forEach(System.out::println);
    }

    //Είμασι στο 0:36:16 του μαθήματος 09.06.26
}
