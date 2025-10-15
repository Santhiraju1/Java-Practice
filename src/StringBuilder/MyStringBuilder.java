package StringBuilder;

public class MyStringBuilder {
    public static void main(String[] args) {
      String a="hello"+"world";
      a.concat("to all");
      StringBuilder b =new StringBuilder("hello"+"world");
      b.append("to all");
      StringBuilder emptyStart=new StringBuilder();
      emptyStart.append("a".repeat(17));
      StringBuilder emptyStart32=new StringBuilder(32);
      emptyStart32.append("b".repeat(17));

      StringBuilder plusBuilder =new StringBuilder("hello"+"world");
      System.out.println(plusBuilder);
      plusBuilder.deleteCharAt(2).insert(2,"ww");
        System.out.println(plusBuilder);
      plusBuilder.replace(2,4,"l");
        System.out.println(plusBuilder);
      plusBuilder.reverse().setLength(7);
        System.out.println(plusBuilder);
      printInfermation(a);
      printInfermation(b);
      printInfermation(emptyStart);
      printInfermation(emptyStart32);

      printInfermation(plusBuilder);
    }
    public static void printInfermation(String string){
        System.out.println("String ="+string);
        System.out.println("String length ="+string.length());
    }
    public static void printInfermation(StringBuilder builder){
        System.out.println("String Builder ="+builder);
        System.out.println("String length ="+builder.length());
        System.out.println("String Builder capacity ="+builder.capacity());
    }
}
