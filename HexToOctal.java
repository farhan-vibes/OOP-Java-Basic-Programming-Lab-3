import java.util.Scanner;

public class HexToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a hexadecimal number: ");
        String hex = sc.next();

        int dec = Integer.parseInt(hex, 16);
        System.out.println("Equivalent of octal number is: " + Integer.toOctalString(dec));
        sc.close();
    }
}