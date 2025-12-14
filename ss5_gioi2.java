package ss5;

import java.util.Scanner;
import java.util.Random;

public class ss5_gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        boolean isValid = false;

        while (!isValid) {
            System.out.println("Nhập độ dài chuỗi 1<=n<=1000: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if(n >=1 && n <= 1000) {
                    isValid = true;
                } else {
                    System.out.println("Độ dài không hợp lệ");
                }
            }
            else {
                System.out.println("Đầu vào không hợp lệ");
                sc.next();
            }
        }
        sc.close();


        String randomStr = randomNumber(n);
        System.out.println("Chuỗi đã tạo: " + randomStr);
    }

    public static String randomNumber(int n) {
        Random rand = new Random();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 10; i++) {
            int charType = rand.nextInt(3);
            char randomChar;
            switch (charType) {
                case 0:
                    randomChar = (char) (rand.nextInt(10) + 48);
                    break;
                case 1:
                    randomChar = (char) (rand.nextInt(26) + 65);
                    break;
                case 2:
                    randomChar = (char) (rand.nextInt(26) + 97);
                    break;
                default:
                    randomChar = ' ';
                    break;
            }
            sb.append(randomChar);
        }
        return sb.toString();
    }
}
