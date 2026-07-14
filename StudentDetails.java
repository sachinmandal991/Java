import java.util.Scanner;

public class StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = getInputString(sc, "Enter your name: ");
        System.out.println("You entered: " + name);
        int age = getInputInt(sc, "Enter your age: ");
        System.out.println("You entered: " + age);
        int rollno = getInputInt(sc, "Enter your roll no: ");
        System.out.println("You entered: " + rollno);
        long phone = getInputLong(sc, "Enter your phone number: ");
        System.out.println("You entered: " + phone);
        double cgpa = getInputDouble(sc, "Enter your CGPA: ");
        System.out.println("You entered: " + cgpa);
        sc.close();
    }
    private static int getInputInt(Scanner sc, String prompt) {
        System.out.println(prompt);
        return sc.nextInt();
    }
    private static long getInputLong(Scanner sc, String prompt) {
        System.out.println(prompt);
        return sc.nextLong();
    }
    private static double getInputDouble(Scanner sc, String prompt) {
        System.out.println(prompt);
        return sc.nextDouble();
    }
    private static String getInputString(Scanner sc, String prompt) {
        System.out.println(prompt);
        return sc.nextLine();
    }
}
