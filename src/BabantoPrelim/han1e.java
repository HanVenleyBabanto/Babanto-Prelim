package BabantoPrelim;

import java.util.Scanner;

public class han1e {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter price of item: ");
        double price = scanner.nextDouble();
        
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        
        double totalAmount = price * quantity;
        
        System.out.printf("Total amount: %.2f%n", totalAmount);
        
        scanner.close();
    }
}
