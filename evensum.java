import java.util.Scanner;

public class evensum {
    public static void main(String[] args) {
        System.out.println("Enter Number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int evensum=0;
        for(int i=0;i<=n;i++){
            if(i%2==0){
            evensum+=i;
        }
     }
    System.out.println(evensum);
       
    }
}
