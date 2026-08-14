import java.util.Scanner;

public class HexToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input a hexadecimal number: ");
        String hex = sc.next();

        int dec = Integer.parseInt(hex, 16);
        System.out.println("Equivalent decimal number is: " + dec);
        sc.close();
    }
}