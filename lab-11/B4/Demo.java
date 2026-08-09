// Write a program in Java to create an interface Car with moveForward, moveBackward,
// moveLeft, moveRight, applyBreak methods, create a class named Swift and Thar which
// implement the Car interface. [B]


package B4;

interface Car{
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}

class Swift implements Car{
    @Override
    public void moveForward(){
        System.out.println("Swift is moving forward");
    }

    @Override
    public void moveBackward(){
        System.out.println("Swift is moving backward");
    }

    @Override
    public void moveLeft(){
        System.out.println("Swift is moving left");
    }

    @Override
    public void moveRight(){
        System.out.println("Swift is moving right");
    }

    @Override
    public void applyBreak(){
        System.out.println("Swift is applying break");
    }
}

class Thar implements Car{
    @Override
    public void moveForward(){
        System.out.println("Thar is moving forward");
    }

    @Override
    public void moveBackward(){
        System.out.println("Thar is moving backward");
    }

    @Override
    public void moveLeft(){
        System.out.println("Thar is moving left");
    }

    @Override
    public void moveRight(){
        System.out.println("Thar is moving right");
    }

    @Override
    public void applyBreak(){
        System.out.println("Thar is applying break");
    }
}


public class Demo{
    public static void main(String[] args){
        Car swift = new Swift();
        Car thar = new Thar();

        System.out.println("---For Swift---");
        swift.moveForward();
        swift.moveBackward();
        swift.moveLeft();
        swift.moveRight();
        swift.applyBreak();

        System.out.println("---For Thar---");
        thar.moveForward();
        thar.moveBackward();
        thar.moveLeft();
        thar.moveRight();
        thar.applyBreak();
    }
}