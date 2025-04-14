package files;

import java.io.*;

public class RW_file {

    public static void main(String[] args) throws IOException {

        String TestFile = "C:\\dn-automation-repo\\SeleniumProject\\temp.txt";
        File fc = new File(TestFile); //created object for java file class

        if(!fc.exists()){
            try {
                fc.createNewFile();   //Create new file
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        //Writing In to file.
        //Create Object of java FileWriter and BufferedWriter class.
        FileWriter fileW = new FileWriter(TestFile);
        BufferedWriter bw = new BufferedWriter(fileW);
        bw.write("Asite Adoddle Marketplace Buyer Vendor Prequal Process");
        bw.newLine();
        bw.write("This is the second line");
        bw.close();

        //Reading from file.
        //Create Object of java FileReader and BufferedReader class.
        FileReader fr = new FileReader(TestFile);
        BufferedReader BR = new BufferedReader(fr);
        String Content = "";

        //Loop to read all lines one by one from file and print It.
        while((Content = BR.readLine())!= null){
            System.out.println(Content);
        }
    }


}
