import java.util.Scanner;
public class SumOfNat{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);        
    System.out.println("Enter the value of n:");
    int n=sc.nextInt();

    int sum=0;
    for(int i=1; i<=n; i++){
        sum = sum + i;
    }
    System.out.println("The sum of first " + n + "natural number is: " + sum);
}
}