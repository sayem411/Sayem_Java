import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        System.out.println("Enter Number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original=n;
        int pal=0;
         while(n>0){
            pal = pal*10 +n%10; 
             n=n/10;
        }
      if(original==pal){
        System.out.println("Palindrome");
       }else{
        System.out.println("Not palindrome");
       }
    }
}
