import java.util.Scanner;

/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator
{
    public static void main(String[] args){
        int reasult;
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the first number: ");
        int firstNum= input.nextInt();
        
        System.out.println("Enter the second number: ");
        int secondNum = input.nextInt();
        
        reasult = firstNum + secondNum;
        System.out.println("The reasult is: " + reasult);
        
        
    }
}