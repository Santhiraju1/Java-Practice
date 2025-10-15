package JavaExamples;

public class World {
    public static void main(String[] args){
        String s="asd as as as";
        int a=0;
        for(char c:s.toCharArray()){
        if(c==' '){
           a++;
        }
       }
      System.out.println(a);
    }

}
