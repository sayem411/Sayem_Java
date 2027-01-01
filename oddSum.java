import java.util.Scanner;

public class oddSum {
    public static void main(String[] args) {
        System.out.println("Enter number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int oddSum=0;
        for(int i=0;i<=n;i++){
            if(i%2!=0){
                oddSum+=i;
            }
        }
        System.out.println("The odd Sum is: " + oddSum);
        sc.close();
    }
}
