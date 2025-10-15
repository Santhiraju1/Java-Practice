package JavaExamples;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Buffer {
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a number : ");
        int a=Integer.parseInt(br.readLine());
        System.out.println("Enter double : ");
        double c=Double.parseDouble(br.readLine());
        System.out.println("Enter your name : ");
        String b=br.readLine();
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    
    }

}
