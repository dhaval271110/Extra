// Write a program that illustrates interface inheritance. Interface A is extended by A1 and
// A2. Interface A12 inherits from both A1 and A2.Each interface declares one constant
// and one method. Class B implements A12.Instantiate B and invoke each of its methods.
// Each method displays one of the constants. [A]

interface A {
    int a = 10;
    void methodA();
}

interface A1 extends A {
    int a1 = 20;
    void methodA1();
}

interface A2 extends A {
    int a2 = 30;
    void methodA2();
}

interface A12 extends A1, A2 {
    int a12 = 40;
    void methodA12();
}

class B implements A12 {
    @Override
    public void methodA() {
        System.out.println("Method A: " + a);
    }

    @Override
    public void methodA1() {
        System.out.println("Method A1: " + a1);
    }

    @Override
    public void methodA2() {
        System.out.println("Method A2: " + a2);
    }

    @Override
    public void methodA12() {
        System.out.println("Method A12: " + a12);
    }

    public static void main(String[] args) {
        B b = new B();
        b.methodA();
        b.methodA1();
        b.methodA2();
        b.methodA12();
    }

}