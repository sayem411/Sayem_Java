import java.util.Scanner;

public class sum_n_num {
    public static void main(String[] args) {
        System.out.println("Enter numbers:");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
       int sum=0;

        for(int i=1;i<=n;i++){
            sum+=i;
        }
        System.out.println("The sum is:"+ sum);
         sc.close();
    }  
}
