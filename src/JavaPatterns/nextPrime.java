package JavaPatterns;

import java.util.Scanner;

// User function Template for Java
class Solution {
    public static int nextPrime(int n) {
        int a=n+1;
        while(true){
            boolean x=true;
            for(int i=2;i*i<=a;i++){
                if(a%i==0){
                    x=false;
                }   
            }
                if(x){
                    return a;
                }
                a++;
        }
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=nextPrime(n);
        System.out.println(num);
        sc.close();
        
    }
}
