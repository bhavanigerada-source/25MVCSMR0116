package basics;

public class example2 {
    public static void main(String[] args) {
        Mathh obj = new Mathh();
        int result = obj.add(10, 20);

        System.out.println(result);
        obj.add(10,20);



    }
}

class Mathh {

    int add(int a, int b) {
        return a + b;
    }


}



