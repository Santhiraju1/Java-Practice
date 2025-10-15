package Functions;

import java.util.Scanner;

public class PrimeFactorization {
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       primeFactorization(n);
        sc.close();
    }
    public static boolean isPrime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
            return true;    
        
    }
    public static void primeFactorization(int n){
        for(int i=2;i<=n;i++){
        if(isPrime(i)){
           while(n%i==0){
            System.out.print(i+" ");
            n=n/i;
           }
        }
    }
    }
   



}
