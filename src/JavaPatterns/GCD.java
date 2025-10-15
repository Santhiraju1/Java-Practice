package JavaPatterns;

import java.util.Scanner;

public class GCD {
    public static int gcd(int a,int b){
        int sum=1;
        int max=Math.min(a, b);
        for(int i=1;i<=max;i++){
            if(a%i==0 && b%i==0){
                sum=i;
            }
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        sc.close();;
        System.out.println(gcd(a,b));
    }

}
