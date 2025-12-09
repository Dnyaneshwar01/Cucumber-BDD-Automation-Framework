package javaLogicBuilding;

public class reverseInterger {


    public static void main(String[] args) {
        int input = 12855543;

        //output should be 321
        int reverse = 0;
        int q = input;
        int ch = input;


        while (ch != 0) {
            ch = q % 10;
            q = q / 10;
            reverse = reverse * 10 + ch;
        }
        System.out.println("Reverse : " + reverse);

//        ch = q % 10;
//        q = q / 10;
//        reverse = reverse * 10 + ch;
//        System.out.println("Q: " + q);
//        System.out.println("Input : " + ch);
//        System.out.println("Reverse : " + reverse);
//
//        System.out.println("=======================");
//
//        ch = q % 10;
//        q = q / 10;
//        reverse = reverse * 10 + ch;
//        System.out.println("Q: " + q);
//        System.out.println("Input : " + ch);
//        System.out.println("Reverse : " + reverse);
//
//        System.out.println("=======================");
//        ch = q % 10;
//        q = q / 10;
//        reverse = reverse * 10 + ch;
//        System.out.println("Q: " + q);
//        System.out.println("Input : " + ch);
//        System.out.println("Reverse : " + reverse);
//
//        System.out.println("=======================");
//        ch = q % 10;
//        q = q / 10;
//        reverse = reverse * 10 + ch;
//        System.out.println("Q: " + q);
//        System.out.println("Input : " + ch);
//        System.out.println("Reverse : " + reverse);

       
    }
}
