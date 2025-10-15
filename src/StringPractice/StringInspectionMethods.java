package StringPractice;

public class StringInspectionMethods {
    public static void main(String[] args) {
        String name="Hello World";
        String empty="  ";
        String blank="     ";
        int length=name.length();
        char a=name.charAt(0);
        int b=name.indexOf("l");
        int c=name.lastIndexOf("l");
        if(empty.isEmpty()){
            System.out.println("The given string is empty + length =");
        }else{
            System.out.println("empty string length = "+empty.length());
        }
        if(blank.isBlank()){
            System.out.println("The given string is blank + length ="+blank.length());
        }
        System.out.println(length);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.printf("index of l from 8 index <-- = %d %n",name.lastIndexOf("l",8));
        System.out.printf("index of l from 3 index --> = %d %n",name.indexOf("l",3));

    }

}
