package week4;

class Venkatesh{

    int height(){
        return 510;
    }

}

class Bhavani extends Venkatesh{
    int height(){
        return 6;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {


        Venkatesh obj1=new Venkatesh();
        Bhavani obj2=new Bhavani();
        System.out.println(obj1.height());
        System.out.println(obj2.height());

    }
}

/*
Inheritance
acquiring properties &methods from 1 class to another class

total 5

single
Multi level
Hierarchal

java does not support Multiple and hybrid


 */
