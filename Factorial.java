import java.util.Scanner;

public class Factorial {
    public static void main(String[]args){
        Scanner input= new Scanner(System.in);

        int result=1;

        int number;

        int count;

        System.out.println("Enter the number : ");
        number= input.nextInt();

        for(int i=1;i<=number;i++){
            count=result*i;
            result=count;


        }
        System.out.println(result);
        


    }
}
