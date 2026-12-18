package week4;
class GrandFather{
    void chubby1() {
        System.out.println("Chubbiness");

    }
}
class Father extends GrandFather{

}
class Vennela extends Father{
    void chubby() {
        System.out.println(" More Chubbiness");

    }
}
    public class FamilyExample {
        public static void main(String[] args) {

            Vennela obj = new Vennela();
            GrandFather obj2=new GrandFather();
            obj.chubby();
            obj.chubby1();
        }
    }



