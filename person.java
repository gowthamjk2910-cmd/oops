package javaproject;

class employee {

    void display() {
        System.out.println("This is Person");
    }
}

class employe extends person {

    void work() {
        System.out.println("Employee is working");
    }
}

class manger extends person {

    void manage() {
        System.out.println("Manager is managing");
    }
}

public class person {

    public static void main(String[] args) {

        employe e1 = new employe();
        e1.display();
        e1.work();

        manger m1 = new manger();
        m1.display();
        m1.manage();

    }
}