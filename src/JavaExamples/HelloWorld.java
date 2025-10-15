package JavaExamples;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class HelloWorld{
     int countA=0,countB=0,countC=0;
    public int Word(String s){
        for(char c:s.toCharArray()){
            if(c=='A'){
                countA++;
            }else if(c=='B'){
                countB++;
            }else if(c=='C'){
                countC++;
            }
        }
        int count=Math.min(countA,(Math.min(countB/2,countC/2)));
        return count<0 ? -1 : count;

    }
    public static void main(String[] args) throws IOException{
        HelloWorld n=new HelloWorld();
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String s=br.readLine();
        System.out.println(n.Word(s));

    }
}




