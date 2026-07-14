abstract class Bike {
        Bike(){
        System.out.println("Blue is running");
    }
    abstract void run();
    void display(){
        System.out.println("Change the speed");
    }
}
class Honda extends Bike {
    void run(){
        System.out.println("Honda is running");
    }
}
class tasty {
    public static void main(String args[]){
        Bike b = new Honda();

        b.run();
        b.display();
    }
}
    

