import java.util.Scanner;
public class AmstrongNumber {
    public static boolean solution(int num) {
        int temp=num;
        int count=0;
        while(temp!=0){
            count++;
            temp=temp/10;
        }
        //step2
        temp=num;
        double result=0;
        while(temp!=0){
            int digit=temp%10;
            result=result+Math.pow(digit,count);
            temp /= 10;
        }
        System.out.println(result + " " +num);
        return result == num;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
        if(solution(num)){
            System.out.println("Amstrong number");
        }else{
            System.out.println("Not Amstrong number");
        }
    }
}

