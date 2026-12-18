package basics;

public class example1 {
    public static void main(String[] args) {

        Baby obj = new Baby();
        obj.age=0;
        obj.name="Bhavani";

        System.out.println(obj.age);
        System.out.println(obj.name);

        obj.cry();
        obj.walk();



        }
    }


class Baby{
    int age;
    String name;

    void cry(){
        System.out.println("baby is crying");
    }
    void walk(){
        System.out.println("baby is walking");
    }
}

