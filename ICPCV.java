import java.util.Scanner;
 
public class ICPCV {
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    long a = sc.nextLong();
    char sign = sc.next().charAt(0);
    long b = sc.nextLong();
    if (sign == '>'){
        if(a>b){
            System.out.println("Right");
        }
        else{
            System.out.println("Wrong");
        }
    }
    if(sign == '<'){
        if(a<b){
            System.out.println("Right");
        }
        else{
            System.out.println("Wrong");
        }
    }
        if(sign == '='){
            if(a == b){
                System.out.println("Right");
            }
            else{
                System.out.println("Wrong");
            }
        }
    }
    }