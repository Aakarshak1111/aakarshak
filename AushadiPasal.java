import java.util.Scanner;

public class AushadiPasal
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=========== Aushadi Pasal Inventory ========/n");
        
        //Medicine 1
        System.out.println("Enter the name of medicine 1: ");
        String M1 = sc.next();
        System.out.println("Enter the price of per tab in NPR: ");
        double P1 = sc.nextDouble();
        System.out.println("Enter the stock quantity: ");
        int Q1 = sc.nextInt();
        double total1 = P1 * Q1;
        
        //Medicine 2
        System.out.println("Enter the name of medicine 2: ");
        String M2 = sc.next();
        System.out.println("Enter the price of per tab in NPR: ");
        double P2 = sc.nextDouble();
        System.out.println("Enter the stock quantity: ");
        int Q2 = sc.nextInt();
        double total2 = P2 * Q2;
        
        //Medicine 3
        System.out.println("Enter the name of medicine 3: ");
        String M3 = sc.next();
        System.out.println("Enter the price of per tab in NPR: ");
        double P3 = sc.nextDouble();
        System.out.println("Enter the stock quantity: ");
        int Q3 = sc.nextInt();
        double total3 = P3 * Q3;
        
        // Display formatted report
        System.out.println("\n===============================================");
        System.out.println("\t   AUSHADHI PASAL INVENTORY REPORT");
        System.out.println("===============================================");
        System.out.println("Medicine Name\tPrice (NPR)\tQuantity\tTotal (NPR)");
        System.out.println("------------------------------------------------");
        System.out.println(M1 + "\t\t" + P1 + "\t\t" + Q1 + "\t\t" + total1);
        System.out.println(M2 + "\t\t" + P2 + "\t\t" + Q2 + "\t\t" + total2);
        System.out.println(M3 + "\t\t" + P3 + "\t\t" + Q3 + "\t\t" + total3);
        System.out.println("------------------------------------------------");
        System.out.println("\nThank you for using Aushadhi Pasal Inventory System!");

        sc.close();
    }
}