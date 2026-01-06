package timus;

import java.util.Scanner;

public class timus_1493 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt() + 1;
        int b = a - 2;
        getResult(a);
        getResult(b);
        System.out.println("No");
        in.close();
    }

    static void getResult(int value){
        int a = value / 100000;
        int b = value / 10000 % 10;
        int c = value / 1000 % 10;
        int d = value / 100 % 10;
        int e = value / 10 % 10;
        int f = value % 10;
        if ((a + b + c) == (d + e + f)){
            System.out.println("Yes");
            System.exit(0);
        }
    }
}
