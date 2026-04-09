import java.awt.*;
import java.util.Scanner;

public class CryptoToolkit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CRYPTO TOOLKIT =====");
            System.out.println("1. Caesar Cipher");
            System.out.println("2. Substitution Cipher");
            System.out.println("3. Transposition Cipher");
            System.out.println("4. XOR Encryption");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.println("ENTER TEXT (UPPERCASE):");
                    String text=sc.nextLine();
                    System.out.print("enter shift:");
                    int shift=sc.nextInt();
                    sc.nextLine();
                    System.out.println("1.encrypt");
                    System.out.println("2.decrypt");
                    int option=sc.nextInt();
                    if(option==1){
                        System.out.println("encrypted: "+caesarEncrypt(text,shift));
                    }else{
                        System.out.println("decrypted: "+caesarDecrypt(text,shift));
                    }
                    break;

                case 2:
                    System.out.println("enter the text(UPPERCASE)");
                    String subText=sc.nextLine();
                    System.out.println("1.encrypt");
                    System.out.println("2.decrypt");
                    int subOption=sc.nextInt();
                    sc.nextLine();
                    if(subOption==1){
                        System.out.println("Encrypted: "+substitutionEncrypt(subText));
                    }else{
                        System.out.println("Decrypted: "+substitutionDecrypt(subText));
                    }
                    break;

                case 3:
                    System.out.println("ENter text(UPPERCASE): ");
                    String tText=sc.nextLine();
                    System.out.println("enter number of cols:");
                    int cols=sc.nextInt();
                    sc.nextLine();
                    System.out.println("1.encrypt");
                    System.out.println("2.decrypt");
                    int tOption=sc.nextInt();
                    sc.nextLine();
                    if(tOption==1){
                        System.out.println("encrypted: "+transpositionEncrypt(tText,cols));
                    }else{
                        System.out.println("decrypted: "+transpositionDecrypt(tText,cols));
                    }
                    break;

                case 4:
                    System.out.println("Enter text: ");
                    String xText=sc.nextLine();
                    System.out.println("Enter key(single character): ");
                    char key=sc.next().charAt(0);
                    sc.nextLine();
                    String encrypted=xorCipher(xText,key);
                    System.out.println("Encrypted: "+encrypted);
                    String decrypted=xorCipher(encrypted,key);
                    System.out.println("Decrypted: "+decrypted);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    static String caesarEncrypt(String text, int shift) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            // Only uppercase letters
            if (ch >= 'A' && ch <= 'Z') {

                char enc = (char)((ch - 'A' + shift) % 26 + 'A');
                result += enc;

            } else {
                result += ch; // keep spaces or other chars
            }
        }

        return result;
    }
    static String caesarDecrypt(String text, int shift) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {

                char dec = (char)((ch - 'A' - shift + 26) % 26 + 'A');
                result += dec;

            } else {
                result += ch;
            }
        }

        return result;
    }
    static String substitutionEncrypt(String text) {

        String plain = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String key   = "QWERTYUIOPASDFGHJKLZXCVBNM";

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {

                int index = plain.indexOf(ch);
                char enc = key.charAt(index);

                result += enc;

            } else {
                result += ch;
            }
        }

        return result;
    }
    static String substitutionDecrypt(String text) {

        String plain = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String key   = "QWERTYUIOPASDFGHJKLZXCVBNM";

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {

                int index = key.indexOf(ch);
                char dec = plain.charAt(index);

                result += dec;

            } else {
                result += ch;
            }
        }

        return result;
    }
    static String transpositionEncrypt(String text, int cols) {

        int rows = (int) Math.ceil((double) text.length() / cols);

        char[][] matrix = new char[rows][cols];

        int k = 0;

        // Fill row-wise
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (k < text.length()) {
                    matrix[i][j] = text.charAt(k++);
                } else {
                    matrix[i][j] = 'X'; // padding
                }
            }
        }

        String result = "";

        // Read column-wise
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                result += matrix[i][j];
            }
        }

        return result;
    }
    static String transpositionDecrypt(String text, int cols) {

        int rows = (int) Math.ceil((double) text.length() / cols);

        char[][] matrix = new char[rows][cols];

        int k = 0;

        // Fill column-wise
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                matrix[i][j] = text.charAt(k++);
            }
        }

        String result = "";

        // Read row-wise
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result += matrix[i][j];
            }
        }

        return result;
    }
    static String xorCipher(String text, char key) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            char res = (char)(ch ^ key);

            result += res;
        }

        return result;
    }
}