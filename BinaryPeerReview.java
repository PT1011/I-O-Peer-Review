/**
 * Name: Parth Thite
 * Date: 1/14/2026
 * Purpose: Decode an encrypted file where 5 is added to every byte in the file.
 */

import java.io.*;
import java.util.Scanner;
 
public class BinaryPeerReview {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        
        // Prompt user for file name (if no name is given then just use the default)
        System.out.print("Enter input file name : ");
        String inputFileName = input.nextLine().trim();
        if (inputFileName.isEmpty()) {
            inputFileName = "Exercise17_14.dat";
        }
        
        // Prompt the user to enter a file name for the new file
        System.out.print("Enter output file name (decrypted file prefferably a .txt): ");
        String outputFileName = input.nextLine().trim();
        
        // Read file and then take out 5 bytes from each byte and then print the new ones into the output file
        try (
            BufferedInputStream in = new BufferedInputStream(new FileInputStream(inputFileName));
            BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(outputFileName))
        ) {
            int value;
            while ((value = in.read()) != -1) {
                out.write(value - 5);
            }
        }
 
        System.out.println("Output saved to: " + outputFileName);

    }
}
 