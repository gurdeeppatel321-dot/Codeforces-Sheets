import java.util.Scanner;
public class ICPCP {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int firstdigit = a/1000;
        if (firstdigit % 2 == 0){
            System.out.println("EVEN");
        }
        else {
            System.out.println("ODD");
        }
 
 
    }
}
