
import java.util.HashMap;
import java.util.Scanner;


public class CeasarCipher {
    public static void main(String[] args) throws Exception {    
        Scanner scanner = new Scanner(System.in);
        int firstInput;
        String secondInput = "";
        System.out.print("Enter 1 for Encryption or 2 for Decryption");
        firstInput = scanner.nextInt();
        scanner.nextLine();

        if (firstInput == 1) {
            System.out.print("Enter your plaintext: ");
            
            secondInput = scanner.nextLine();

        }

        else if (firstInput == 2) {
            System.out.print("Enter your CIPHER TEXT: ");
            
            secondInput = scanner.nextLine();
        }

        else {
            System.out.println("Please enter a valid number!");
        }


        scanner.close();
        
        CeasarCipher cc = new CeasarCipher(firstInput, secondInput);
    }

    /* CeaserCipher
     * Input1 takes two inputs 
     * 1 means encryption
     * 2 means decryption
    */

        HashMap<Character, Integer> letters = new HashMap<>();
        HashMap<Integer, Character > num_letters = new HashMap<>();

    public CeasarCipher(int input1, String inputText) {
        init_hashMap();
        if (input1 == 1) {
            // String convertedToLowerCase = inputText.toLowerCase();
            encrypt(inputText);
        }
        else {
            decrypt(inputText);
        }


    }

    private void encrypt(String plainText) {
        String encryptedText = "";

        for (char letter_to_map : plainText.toCharArray()) {

            int num_value = letterMapping(letter_to_map);

            int caesar = (num_value + 3) % 26;

            // System.out.println(caesar);

            encryptedText += numberMapping(caesar);

        }

        System.out.println(encryptedText);

    }
    private void decrypt(String cipherText) {
        String decryptedText = "";

        for (char letter_to_map : cipherText.toCharArray()) {

            int num_value = letterMapping(letter_to_map);
            int subtraction_val = num_value - 3;
            int caesar;
            // int caesar = (num_value - 3) % 26;
            
            if (subtraction_val < 0) {
                caesar = (26 - Math.abs(subtraction_val)) % 26;
            } else {
                caesar = (num_value - 3) % 26;
            }
            

            // System.out.println(caesar);

            decryptedText += numberMapping(caesar);

        }

        decryptedText = decryptedText.toLowerCase();

        System.out.println(decryptedText);
    }

    private void init_hashMap(){
        char letter_ascii_upper = 65;
        
        for (int i = 0; i < 26; i++) {
            letters.put(letter_ascii_upper, i);
            num_letters.put(i, letter_ascii_upper);

            letter_ascii_upper += 1;
            
        }  
        letter_ascii_upper = 65;
    }

    private int letterMapping(char letter) {
        // letters is hashmap ds that stores all letters in uppercase form


        int found_num = letters.get(Character.toUpperCase(letter));
        
        return found_num;
            // return num_letters.get(found_num);
    }

    private char numberMapping(int num) {
        // letters is hashmap ds that stores all letters in uppercase form


        char found_char = num_letters.get(num);
        
        return found_char;
    }

}
