
/**
 * Write a description of class TutorialC4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TutorialC4
{
    int age;//instance variable
    public static void main (String[] args){
        
        int i= 100;
        System.out.println(i);
        
        //Implicit typecasting
        double db = i;
        System.out.println(db);
        
        long lg = i;
        System.out.println(lg);
        
        //Explicit Typecasting
        byte b = (byte)i;
        System.out.println(b);
        
        //Exception in arithemetic
        
        byte bt = 10;
        byte bts = 11;
        
        byte sum = (byte)(bt + bts);
        System.out.println(sum);
        
        short s = 11;
        short st = 12;
        
        short add = (short)(s + st);
        System.out.println(add);
        
        char c = 'a';
        char ch = 'b';
        
        int charAdd = (int)(c + ch);
        System.out.println(charAdd);
        
        //MAX , MIN , SIZE and Bytes
        
        System.out.println(Byte.MAX_VALUE);// return maximum value 
        System.out.println(Byte.MIN_VALUE);// return minimum value
        System.out.println(Byte.SIZE);// return in bits
        System.out.println(Byte.BYTES);// return in bytes
        
        //Escape Sequence 
        
        System.out.println("Hello\nWorld"); // new line
        System.out.println("Hamro\tNepal"); // tab space
        System.out.println("She said \"Hi\" "); // Double Cotation
        
        // Unicode Escape Sequence
        
        String name =  "\u0906\u0915\u0930\u094d\u0937\u0915 \u0930\u093F\u091C\u093E\u0932";
        System.out.println("\u2764");
        System.out.println(name);
    }
}