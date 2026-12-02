import java.util.Scanner;

public class RemainingBalance {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the money : ");
        int money=sc.nextInt();
        System.out.println("Enter a purchased amount : ");
        int amount=sc.nextInt();
        System.out.println("Remaining Balance :"+(money-amount));
    }
}
