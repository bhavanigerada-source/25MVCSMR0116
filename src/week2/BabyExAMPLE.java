package week2;

class Baby{
    String name;
    int age;

    Baby(String name){
        this.name=name;
    }
    void cry(){
        System.out.println("baby is crying");
    }
}

public class BabyExAMPLE {
    public static void main(String[] args) {
        Baby obj = new Baby("bhavani");
        System.out.println(obj.name);
    }
}
