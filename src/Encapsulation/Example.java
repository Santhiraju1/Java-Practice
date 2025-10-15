package Encapsulation;

public class Example {
    private String name;
    private int age;
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

    public static void main(String[] args) {
        Example a=new Example();
        a.setName("raju");
        a.setAge(25);
        System.out.println("Name = "+a.getName());
        System.out.println("Age = "+a.getAge());

    }
}
