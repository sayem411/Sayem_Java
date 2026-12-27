import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        System.out.println("Enter The number:");
       Scanner sc=new Scanner(System.in); 
       int n=sc.nextInt();
       if(n%2==0){
        System.out.println("The number is Even");
       }
       else{
        System.out.println("The number is Odd");
       }
    }
}
