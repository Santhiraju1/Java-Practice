package JavaPatterns;

import java.util.Scanner;

public class RightAl {
    public static void rightal(int n){
       for(int i=1;i<=n;i++){
        for(int j=i;j<=n;j++){
            if(i==1 || i==n || j==i || j==n){
                System.out.print("* ");
            }else{
                 System.out.print("  ");
            }
        }
       
        System.out.println();
       }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        rightal(n);
        sc.close();
    }

}
