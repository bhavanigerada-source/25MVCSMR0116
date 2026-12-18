package week5;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a , int b , int c){
        return a+b+c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {

        Mat obj = new Mat();

        int res1=obj.add(30,50);
        int res2=obj.add(50,80,30);
        System.out.println(res1);
        System.out.println(res2);
    }
}
/*
Polymorphism  -2 types

CompileTime Polymorphism (method overloading)
Runtime Polymorphism (method overloading)

CompileTime Polymorphism (method overloading)
-------------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different
-------------------------------------------
Runtime Polymorphism (method overriding)

-----------------------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same

 */
