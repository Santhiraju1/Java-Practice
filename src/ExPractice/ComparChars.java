package ExPractice;

import java.util.Scanner;

public class ComparChars{
  
    
    public static void countChars(String name){
        int sum=0;
      for(int i=0;i<name.length();i++){
        if(name.charAt(i)=='A'){
            sum++;
        }
      }
      System.out.println(sum);

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        countChars(name);
        sc.close();
    }
}