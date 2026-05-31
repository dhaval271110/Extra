// Write a Java program to create an interface Playable with a method play() that takes no
// arguments and returns void. Create three classes Football, Volleyball, and Basketball
// that implement the Playable interface and override the play() method to play the
// respective sports. [C]


package C5;

interface Playable{
    void play();
}

class Football implements Playable{
    @Override
    public void play(){
        System.err.println("Playing Football");
    }
}

class Volleyball implements Playable{
    @Override
    public void play(){
        System.err.println("Playing vallyball");
    }
}

class Basketball implements Playable{
    @Override
    public void play(){
        System.err.println("Playing Basketball");
    }
}

public class Demo {
    public static void main(String[] args) {
        Playable football = new Football();
        Playable vallyball = new Volleyball();
        Playable basketball = new Basketball();

        football.play();
        vallyball.play();
        basketball.play();
    }
}
