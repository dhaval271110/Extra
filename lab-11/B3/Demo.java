// The Transport interface declares a deliver () method. The abstract class Animal is the
// super class of the Tiger, Camel, Deer and Donkey classes. The Transport interface is
// implemented by the Camel and Donkey classes. Write a test program that initialize an
// array of four Animal objects. If the object implements the Transport interface, the
// deliver () method is invoked. [B]
package B3;

interface Transport{
    void deliver();
}

abstract class Animal{
    String name;
    Animal(String name){
        this.name = name;
    }
}

class Tiger extends Animal{
    Tiger(String name){super(name);}
}

class Deer extends Animal{
    Deer(String name){super(name);}
}

class Donkey extends Animal implements Transport{
    Donkey(String name){super(name);}
    @Override
    public void deliver(){
        System.out.println(name);
    } 
}

class Camel extends Animal implements Transport{
    Camel(String name){super(name);}
    @Override
    public void deliver(){
        System.out.println(name);
    }
}

public class Demo {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];
        animals[0] = new Tiger("tiger");
        animals[1] = new Deer("deer");
        animals[2] = new Donkey("donkey");
        animals[3] = new Camel("camel");

        System.out.println("Processing Animals:");
        
        for (Animal animal : animals) {
            System.out.print("- Checking " + animal.name + ": ");
            
            if (animal instanceof Transport) {
                ((Transport) animal).deliver();
            } else {
                System.out.println("Not a transport animal.");
            }
        }
    }
}