// import java.util.ArrayList;
// import java.util.Collections;
// import java.util.Comparator;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.Set;
// import java.util.TreeSet;

import java.util.*;

// Part-A-1
class Product implements Comparable<Product> {

    private int id;
    public String name;
    public String category;
    public double price;
    public double rating;

    Product(int id, String name, String category, double price, double rating) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.rating = rating;
    }

    @Override
    public int compareTo(Product that) {
        // Part-A-2
        if (this.price == that.price) {
            return this.name.compareTo(that.name);
        }

        // Part-A-1
        return Double.compare(this.price, that.price);
    }

    // Part-A-3
    @Override
    public String toString() {
        return "{Product Id: " + this.id + ", Name: " + this.name + ", Category: " + this.category + ", Price: "
                + this.price + ", Rating: "
                + this.rating + "}\n";
    }


    // Part-C-3
     @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id; // Only compare by id
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // Only hash by id
    }
}

class customComparator1 implements Comparator<Product> {

    public int compare(Product o1, Product o2) {

        if (o1.rating == o2.rating) {
            return Double.compare(o1.price, o2.price);
        }

        return Double.compare(o2.rating, o1.rating);
    }
}

// Part-D-1
class customComparator3 implements Comparator<Product> {

    public int compare(Product o1, Product o2) {

        if (o1.rating == o2.rating) {
            return Double.compare(o2.price, o1.price);
        }

        return Double.compare(o2.rating, o1.rating);
    }
}

class customComparator2 implements Comparator<Product> {

    public int compare(Product o1, Product o2) {

        if (o1.category.equals(o2.category)) {
            return o2.name.compareTo(o1.name);
        }

        return o1.category.compareTo(o2.category);
    }
}

public class Collection_Practice {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Wireless Headphones", "Electronics", 299.99, 4.5);
        Product p2 = new Product(102, "Smart Watch", "Electronics", 299.99, 4.8);
        Product p3 = new Product(103, "Mechanical Keyboard", "Electronics", 149.50, 4.8);
        Product p4 = new Product(104, "Coffee Maker", "Home", 49.99, 4.2);
        Product p5 = new Product(105, "Desk Lamp", "Home", 49.99, 4.2);
        Product p6 = new Product(106, "Clean Code", "Books", 19.99, 4.9);
        Product p7 = new Product(106, "Clean Code", "Books", 55.9, 4.9);

        List<Product> products = new ArrayList<>();

        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        products.add(p6);

        System.out.println("All products Before Sorting: " + products);

        // Part-B-1
        // Collections.sort(products);

        // Part-B-2
        // Collections.sort(products, new customComparator1());

        // Part-B-3
        Collections.sort(products, new customComparator2());

        System.out.println("All products After Sorting: " + products);

        // Part-C-1------------------------------------
        Set<String> category_set = new TreeSet<>();
        for (Product p : products) {
            category_set.add(p.category);
        }
        System.out.println(category_set);

        // Part-C-2
        Map<String, List<String>> mp = new HashMap<>();
        for (Product p : products) {
            mp.computeIfAbsent(p.category, k -> new ArrayList<>()).add(p.name);
        }
        for(String k : mp.keySet()){
            List<String> temp = mp.get(k);
            System.out.print(k + "---->>");
            for(String s : temp){
                System.out.print(s + ",");
            }
            System.out.println();
        }
        
        
        // Part-C-3
        HashSet<Product> hs = new HashSet<>();
        hs.add(p1);
        hs.add(p2);
        hs.add(p3);
        hs.add(p4);
        hs.add(p5);
        hs.add(p6);
        hs.add(p7);
    
        System.out.println(hs);


        // Part-D-1
        PriorityQueue<Product> order = new PriorityQueue<>(new customComparator3());
        
        // Part-D-2
        for (Product p : products) {
            order.offer(p);
        }
        
        // Part-D-3
        System.out.println("Top 1 product: "+ order.poll());
        System.out.println("Top 2 product: "+ order.poll());
        System.out.println("Top 3 product: "+ order.poll());

    }
}