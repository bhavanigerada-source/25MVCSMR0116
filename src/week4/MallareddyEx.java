package week4;

class Mallareddy{
    int id;
    String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Mallareddy(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class MallareddyEx {
    public static void main(String[] args) {

        Mallareddy obj =new Mallareddy(5253,"Vidhyapeeth");
        System.out.println(obj.id);


    }

}
