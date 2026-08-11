import java.util.Scanner;

public class add{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter First Number:");
        int num1=scan.nextInt();
        System.out.println("Enter Second Number:");
        int num2=scan.nextInt();
        int sum=num1+num2;
        System.out.println("Sum of the numbers is: "+sum);
    }
}