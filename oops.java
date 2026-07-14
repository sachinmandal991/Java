class pen{
    String color;
    String type; //ball point; gel
    public void write(){
        System.out.println("write something");
    }
    public void printcolor(){
        System.out.println(this.color);
     }
}
class Student {
     String name;
     int age;
        public void printInfo(){
            System.out.println(this.name);
            System.out.println(this.age);
        }
    // Student(){
    //     System.out.println("constructor called");
    // }   
    // Student(String name, int age) {
    //     this.name = name;
    //     this.age = age;
    // }
    Student(Student s2) {
        this.name = s2.name;
        this.age = s2.age;
    }
    Student() {
        
    }

}


 

public class oops {
    public static void main(String args[]){
        // pen pen1 = new pen();
        // pen1.color = "blue";
        // pen1.type = "gel";
        // Student s1 = new Student("sachin", 24);
        Student s1 = new Student();
        s1.name = "aman";
        s1.age = 24;
        Student s2 = new Student(s1);
        s2.printInfo();
        // s1.name = "sachin";
        // s1.age = 21;    
        
        // s1.printInfo();
        // pen pen2 = new pen();
        // pen2.color = "black";
        // pen2.type = "ballpoint";

        // pen1.printcolor();
        // pen2.printcolor();

    }

}
    
    

