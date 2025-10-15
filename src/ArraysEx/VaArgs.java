package ArraysEx;


public class VaArgs {
    public static void main(String... args) {
        System.out.println("Hello mom again");
        String[] strArray={"ravi","balu","babu","raj"};
        textMethod(strArray);
    }
    public static String[] textMethod(String[] testList){
        for(String Alist : testList){
            System.out.println(Alist);
        }
        return testList;


    }

}
