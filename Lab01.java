import java.util.Scanner;

/**
 * Write a description of class Lab01 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Lab01
{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first number");
        
        int firstNum = input.nextInt();
        System.out.println("my first number is: " + firstNum);
        
        System.out.println("my second number is: ");
        double secondNum = input.nextDouble();
        System.out.println("My second number is: " + secondNum);
        
        System.out.println("Enter your name is: ");
        String name = input.next();
        System.out.println("My name is: " + name);
        
        //Ternery Operator
        System.out.println("ask for the age: ");
        int age = input.nextInt();
        String isValid = (age >= 18)? "He/She can vote" : "He/She cannot vote";
        System.out.println(isValid);
        
    }

 
}