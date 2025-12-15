package m3_activity1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductList {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                // create a list of products
                List<String> products = new ArrayList<>();
                products.add("Laptop");
                products.add("Mouse");
                products.add("Keyboard");
                products.add("Monitor");
                products.add("Printer");

                // print all products
                System.out.println("All products:");
                printProducts(products);

                // add and remove products
                products.add("Webcam");
                products.remove("Mouse");

                System.out.println("\nAfter adding and removing products:");
                printProducts(products);

                // search using for-loop
                System.out.print("\nEnter product name to search: ");
                String searchItem = scanner.nextLine();

                boolean found = false;
                for (String product : products) {
                	
                        if (product.equalsIgnoreCase(searchItem)) {
                        	
                                found = true;
                                break;
                                
                        }
                        
                }

                if (found) {
                	
                        System.out.println("Product found: " + searchItem);
                        
                } else {
                	
                        System.out.println("Product not found.");
                        
                }
                
                scanner.close();
                
        } // end of main

        private static void printProducts(List<String> products) {
        	
                for (int i = 0; i < products.size(); i++) {
                	
                        System.out.println((i + 1) + ". " + products.get(i));
                        
                }
                
        } // end of printProducts
        
} 
