import java.util.Scanner;

public class Seconds {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter seconds : ");
        int sec=sc.nextInt();
        int days=sec/86400;
        int rs=sec%86400;
        int hours=rs/3600;
        int Minite=rs%3600;
        System.out.println("Days : "+days);
        System.out.println("Hours : "+hours);
        System.out.println("Minite : "+Minite);
    }
}
