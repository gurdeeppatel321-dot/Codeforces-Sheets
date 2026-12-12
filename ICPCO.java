import java.util.Scanner;

public class ICPCO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expr = sc.next();

        char op = ' ';
        int pos = -1;

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                op = ch;
                pos = i;
                break;
            }
        }

        long A = Long.parseLong(expr.substring(0, pos));
        long B = Long.parseLong(expr.substring(pos + 1));

        switch (op) {
            case '+':
                System.out.println(A + B);
                break;
            case '-':
                System.out.println(A - B);
                break;
            case '*':
                System.out.println(A * B);
                break;
            case '/':
                System.out.println(A / B); // integer division
                break;
        }
    }
}