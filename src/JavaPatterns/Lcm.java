package JavaPatterns;

import java.util.Scanner;

public class Lcm {
    public static void lcm(int a,int b){
        int x=Math.max(a, b);
        int y=a*b;
        int ans=1;
        for(int i=x;i<=y;i++){
           if(i%a==0 && i%b==0){
              ans=i;
              break;
           }
        }
        System.out.println("LCM of a and b is = "+ans);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        lcm(a,b);
        sc.close();
    }

}
