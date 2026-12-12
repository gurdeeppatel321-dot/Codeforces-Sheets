import java.util.Scanner;
public class ICPCF {
public static void main(String [] args){
    Scanner sc = new Scanner (System.in);
    long N = sc.nextLong();
    long M = sc.nextLong();
    long x =  N % 10 ;
    long y = M % 10 ;
    System.out.println(x + y);
}    
}