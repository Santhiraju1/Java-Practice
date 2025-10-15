package Functions;

import java.util.Scanner;

public class FirstDigitOfNum {
    public static int firstNum(int n){
        
        if(n<10){
          return n;  
        }else{
            while(n>=10){
              n=n/10;
            }
            return n;
        }
    }
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int ans=firstNum(n);
      System.out.println(ans);
      sc.close();
      
    }

}
