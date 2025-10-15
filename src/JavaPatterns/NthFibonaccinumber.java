package JavaPatterns;

import java.util.Scanner;

public class NthFibonaccinumber {
    public static void fibonacci(int n){
        
     if(n>=0){
         int a=0;
        int b=1;
        int temp=1;
        if(n==0){
          System.out.print(0);  
        }else if(n==1){
           System.out.print(1);   
        }
        for(int i=2;i<=n;i++){ 
        temp=a+b;
        a=b;
        b=temp;
        }
         System.out.print(temp);
     }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        fibonacci(n);
        sc.close();
    }

}
