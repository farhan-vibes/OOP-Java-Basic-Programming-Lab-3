import java.util.Scanner;

public class HexToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Hexadecimal Number : ");
        String hex = sc.next();

        int dec = Integer.parseInt(hex, 16);
        System.out.println("Equivalent Binary Number is: " + Integer.toBinaryString(dec));
        sc.close();
    }
}