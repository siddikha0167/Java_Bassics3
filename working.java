import java.util.Scanner;

public class working {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter checkin time(in railway timming) :");
        int tin=sc.nextInt();
        System.out.println("Enter checkout time(in railway timing) :");
        int tout=sc.nextInt();
        int totalTime=tout-tin;
        int hours=totalTime/100;
        int min=totalTime%100;
        System.out.println(hours+" Hours "+min+" Minnite");

    }
}
