import java.util.Scanner;
public class ICPCG {
    public static void main ( String []args){
        Scanner sc = new Scanner (System.in);
        long n = sc.nextLong();
        long x = n*(n+1)/2;
        System.out.println(x);
        
    }
}