package javaproject;

class Parent {

    void display() {
        System.out.println("This is Parent class");
    }
}

public class singleinhertitance extends Parent {

    public static void main(String[] args) {

        singleinhertitance obj = new singleinhertitance();

        obj.display();
    }
}