package JavaPatterns;

import java.util.Scanner;

public class EmptyRightAngle {
    public static void emright(int n){
        int i=1;
        while(i<=n){
              int j=1; 
                while(j<=i){
                    if(i==1 || i==n || j==1 || j==i){
                   System.out.print("* ");
                    }else{
                        System.out.print("| ");
                    }
                   j++;
                }
                System.out.println();
            i++;

        }
        }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
        
           emright(n);
            sc.close();
        
    }

}
