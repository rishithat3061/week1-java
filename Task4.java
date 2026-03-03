import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Your Age");
        int age=s.nextInt();
        System.out.println("Enter you Percentage");
        double percentage=s.nextDouble();
        System.out.println("Enetr your name");
        String name=s.next();
        System.out.println("MY DETAILS");
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Percentage:"+percentage);
    }
}
