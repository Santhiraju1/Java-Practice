package JavaExamples;
@FunctionalInterface
public interface Car {
   public int div(int i,int j);
   public static void mul(int i,int j){
       System.out.println("this is a static method"+i*j);

   }

    public static void main(String[] args) {
       try {
           Car a = (int i, int j) -> i / j;
        System.out.println(a.div(3,0));
       }catch (Exception e){
           System.out.println("Number is not divide by Zero "+e);
       }
    }
}

