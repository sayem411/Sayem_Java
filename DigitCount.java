import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        System.out.println("Enter Number:");
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int count=0;
        
        while(n>0){
             count++;
              n/=10;
        }
        if(count==0){
        count=1;
        }
        System.out.println(count);
        
    }
}
