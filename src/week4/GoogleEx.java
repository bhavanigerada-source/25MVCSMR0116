package week4;

class GoogleAccount{
     private int id;
      private String pwd;

    public int getId() {
        return id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }
}

public class GoogleEx {
    public static void main(String[] args) {

        GoogleAccount obj= new GoogleAccount(116,"bhavani");

        System.out.println(obj.getId());

        obj.setPwd("bhavani@23");





    }
}
