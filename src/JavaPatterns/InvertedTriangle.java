package JavaPatterns;

import java.util.Scanner;

public class InvertedTriangle {
     public static void patterns(int n){
     int i=1;
     while(i<=n){
          int j=1;
          while(j<=n-i){
               System.out.print(" ");
               j++;
          }
          while(j<=n){
            System.out.print("*");
            j++;
          }
          System.out.println();
          i++;
     }
     }
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        patterns(n);
          sc.close();
     }
    }

