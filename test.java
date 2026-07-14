  abstract class Shape {
    
        abstract void display();
    }
    class Circle extends Shape{
        void display(){
            System.out.println("drawing circle");
        }

    }
    class Rectangle extends Shape{
        void display(){
            System.out.println("drawing circle");
        }
    }
    class test {
        public static void main(String args[]){
            Shape s = new Circle();
            Shape p = new Rectangle();

            s.display();
            p.display();
        }
    }
    

