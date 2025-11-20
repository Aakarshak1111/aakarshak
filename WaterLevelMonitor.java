import java.util.Scanner;

/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        
        System.out.println("enter the first Water level: ");
        int waterLevel1 = input.nextInt();
        String check1 = (waterLevel1 >=1000)? "Warning" : "It is safe";
        System.out.println(check1);
        
        System.out.println("enter the second water level: ");
        int waterLevel2 = input.nextInt();
        String check2 = (waterLevel2 >=1000)? "Warning" : "It is safe";
        System.out.println(check2);
        
        System.out.println("enter the third water level: ");
        int waterLevel3 = input.nextInt();
        String check3 = (waterLevel3 >=1000)? "Warning" : "It is safe";
        System.out.println(check3);
        
        
    }
}