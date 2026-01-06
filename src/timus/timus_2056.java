package timus;

import java.util.Scanner;

public class timus_2056 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int four = 0;
        int five = 0;
        for(int i = 0; i < n; i++){
            switch (in.nextInt()){
                case 3:
                    System.out.println("None");
                    System.exit(0);
                case 4:
                    four++;
                    break;
                case 5:
                    five++;
            }
        }
        double average = (double)(five * 5 + four * 4) / (five + four);
        String result;
        if (four == 0){
            result = "Named";
        } else if (average >= 4.5){
            result = "High";
        } else {
            result = "Common";
        }
        System.out.println(result);
        in.close();
    }
}
