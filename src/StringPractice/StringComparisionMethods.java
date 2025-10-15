package StringPractice;

public class StringComparisionMethods {
    public static void main(String[] args) {
        String name = "Hello World";
        if (name.contains("l")) {
            System.out.println("l letter is contains in name");
        }
        if (name.endsWith("World")) {
            System.out.println("world word is a last name");
        } else {
            System.out.println("World is not a last word");
        }
        if (name.startsWith("H")) {
            System.out.println("name start with  H letter");
        }
        if (name.equals("Hello World")) {
            System.out.println("name is equals with given name");
        }
        if (name.equalsIgnoreCase("hello world")) {
            System.out.println("the name is ignore equals with given name");
        }
        System.out.println("==========================================");
        String subv = name.substring(0);
        System.out.println("substring total : " + subv);

        String BirthDay = "24/03/2001";
        int birthYear = BirthDay.indexOf("2001");
        System.out.println(birthYear);
        String Year = BirthDay.substring(birthYear);
        System.out.println("Birth Year = " + Year);
        System.out.println("Birth Month = " + BirthDay.substring(3, 5));
        System.out.println("==========================================");
        String newDate = String.join("/", "03", "05", "1945");
        System.out.println("new date = " + newDate);
        System.out.println("replace / =" + newDate.replace("/", "-"));
        System.out.println("replace first one =" + newDate.replaceFirst("/", "-"));
        System.out.println("replace all =" + newDate.replaceAll("/", "---"));

        System.out.println("abcd\n".repeat(3));
        System.out.println("-".repeat(20));
        System.out.println("abcd\n".repeat(3).indent(6));
        System.out.println("-".repeat(20));
        System.out.println("   abcd\n".repeat(3).indent(-2));
        System.out.println("-".repeat(20));
    }

}
