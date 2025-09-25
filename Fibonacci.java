import java.util.Scanner;
public class FIbonacci{


public static void main(String[] args) {

    Scanner input= new Scanner (System.in);

    int a=1;
    int b=0;

    int number=input.nextInt();

    for(int i=1;i<number;i++){

        int c=a+b;
        b=a;
        a=c;
        System.out.println(c);


    }

    
    
}

}