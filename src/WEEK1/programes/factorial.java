package WEEK1.programes;

public class factorial {
    public static void main(String[] args) {
        int num = 5;

        if (num == 0) {
            System.out.println(1);
        }

        int res = 1;
        for (int i = num; i >= 1; i--) {
            res = res * i;

        }

        System.out.println(res);
    }
}