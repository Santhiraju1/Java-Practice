package JavaPatterns;

import java.util.Scanner;

public class PrimeNumber {
    public static void primenum(int n){
        boolean ans = true;
        if(n<=1){
            ans=false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
            ans=false;
            }
        }
        if(ans){
            System.out.println("Prime");
        }else{
            System.out.println("Not Prime");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        primenum(n);
        sc.close();
    }

}
