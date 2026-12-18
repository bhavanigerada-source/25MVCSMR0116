package week2;

class ChatBandar {
    ChatBandar(){
        System.out.println("constructor is valid");
    }
    int puri;
    int katlet;

    void katletMaking() {
        System.out.println(puri);
    }

    void puriMaking() {
        System.out.println(katlet);
    }
}

public class PanipuriExample {
    public static void main(String[] args) {

        ChatBandar obj = new ChatBandar();
        obj.puri = 10;
        obj.katlet = 40;
        obj.katletMaking();
        obj.puriMaking();
    }
}
