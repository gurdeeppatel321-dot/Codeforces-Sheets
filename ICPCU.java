
import java.util.Scanner;
public class ICPCU {
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    double x = sc.nextDouble();
    long intpart = (long)x;
    double decimalpart = x - intpart;
    if (decimalpart == 0){
        System.out.println("int "+ intpart);
    }
    else{
        System.out.printf("float %d %.3f%n", intpart, decimalpart);
    }
    }
    
}
