package Collections;

public class ArrayConcept {

    public static void main(String[] args) {
        int[] number = new int[5];
        number[0] = 10;
        number[1] = 10;
        number[3] = 59;
        number[4] = 58;

        //for loop
        for(int i = 0; i<number.length; i++) {
            System.out.println(number[i]);

        }
        String[] orgName = {"Asite org 1", "Asite org 2", "Asite org 3"};

        //for each loop
        for(String org : orgName) {
            System.out.println(org);
        }

    }
}
