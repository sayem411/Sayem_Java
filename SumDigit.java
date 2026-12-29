import java.util.Scanner;

public class SumDigit {
    public static void main(String[] args) {
        System.out.println("Enter number:");
        Scanner sc = new Scanner(System.in);
        int sum =0;
        int n = sc.nextInt();
        while(n>0){
            sum = sum+n%10; 
             n=n/10;
        }
        System.out.println(sum);
        sc.close();
    }
}
