import java.util.Scanner;

public class Restaurent {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Total bill : ");
        int amount=sc.nextInt();
        System.out.println("Enter no.of people :");
        int n=sc.nextInt();
        System.out.println("Bill per people : "+(amount/n));
    }
}
