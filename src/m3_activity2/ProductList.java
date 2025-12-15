package m3_activity2;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ProductList {

        public static void main(String[] args) {
        	
                Set<String> products = new HashSet<>();
                products.add("Laptop");
                products.add("Monitor");
                products.add("Mouse");
                products.add("Keyboard");
                products.add("Printer");

                Scanner input = new Scanner(System.in);
                int choice;

                do {
                	
                        System.out.println("Select an option:");
                        System.out.println("1. Search a product");
                        System.out.println("2. Add a product");
                        System.out.println("3. Print all products and count");
                        System.out.println("4. Exit");
                        System.out.print("> ");

                        choice = input.nextInt();
                        input.nextLine();

                        switch (choice) {
                                case 1:
                                        System.out.print("Enter product name to search: ");
                                        String search = input.nextLine();
                                        if (products.contains(search)) {
                                        	
                                                System.out.println("Product found: " + search);
                                                
                                        } else {
                                        	
                                                System.out.println("Product not found!");
                                                
                                        }
                                        break;

                                case 2:
                                        System.out.print("Enter product name to add: ");
                                        String add = input.nextLine();
                                        if (products.add(add)) {
                                        	
                                                System.out.println("Product added: " + add);
                                                
                                        } else {
                                        	
                                                System.out.println("Product already exists!");
                                                
                                        }
                                        break;

                                case 3:
                                        System.out.println("All products:");
                                        for (String product : products) {
                                                System.out.println(product);
                                                
                                        }
                                        
                                        System.out.println("Total unique products: " + products.size());
                                        break;

                                case 4:
                                        System.out.println("Exiting...");
                                        break;

                                default:
                                        System.out.println("Invalid option!");
                                        
                        }

                        System.out.println();

                } while (choice != 4);

                input.close();
                
        } // end of main
        
}
