package JavaPatterns;

import java.util.Scanner;

public class Fractional {
    public static int fun(int n){
        int sum=1;
       while(n>0){
        sum=n*sum;
        n--;
       }
       return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       sc.close();
        System.out.println(fun(n));
    }

}
