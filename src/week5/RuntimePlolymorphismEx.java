package week5;

class YaminiDad{
    void laddu(){
        System.out.println("YaminiDad Won");
    }

        }

class Yamini extends YaminiDad {
    void laddu() {
        System.out.println("Yamini Won");

    }

    void jumka(){
        System.out.println("Gold Jumka");
    }
}
public class RuntimePlolymorphismEx {
    public static void main(String[] args) {

//         YaminiDad obj = new YaminiDad();
//         Yamini obj1 = new Yamini();


        YaminiDad obj1 = new Yamini();
        obj1.laddu();

        Yamini obj = new Yamini();
        obj.jumka();


    }
}

/*
 YaminiDad obj = new Yamini();
reference          actual object
 */
