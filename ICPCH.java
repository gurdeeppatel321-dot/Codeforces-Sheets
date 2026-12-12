import java.util.Scanner;
public class ICPCH {
    public static void main ( String []args){
        Scanner sc = new Scanner (System.in);
        double A = sc.nextDouble();
        double B = sc.nextDouble();
        long floorResult = (long) Math.floor(A/B);
         long ceilResult = (long) Math.ceil(A/B);
          long roundResult = Math.round(A/B);
        System.out.println("floor " + (int)A + " / " + (int)B + " = " + floorResult);
        System.out.println("ceil " + (int)A + " / " + (int)B + " = " + ceilResult);
        System.out.println("round " + (int)A + " / " + (int)B + " = " + roundResult);
    }
}