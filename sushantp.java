import java.util.*;
import java.util.Scanner;
public class sushantp {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
// int button = sc.nextInt();
        int num = sc.nextInt();
        System.out.println("Enter your choice (1-5): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
    //     if (var2 == 1) {
    //         System.out.println("Hello");
    //      } else if (var2 == 2) {
    //         System.out.println("Namaste");
    //      } else if (var2 == 3) {
    //         System.out.println("Bonjour")
    //      } else {
    //         System.out.println("Invalid");
    //      }

    // switch(button){
    //     case 1 : System.out.println("Hello");
    //     break;
    //     case 2 : System.out.println("Namaste");
    //     break;
    //     case 3 : System.out.println("Bonjour");
    //     break;
    //     default : System.out.println("Invalid");

     switch(num){
        case 1 : System.out.println(a + b);
        break;
        case 2 : System.out.println(a - b);
        break;
        case 3 : System.out.println(a * b);
        break;
        case 4: System.out.println(a / b);
        break;
        case 5 : System.out.println(a % b);
        break;
        default : System.out.println("Invalid");
    }
}

    
}
    
