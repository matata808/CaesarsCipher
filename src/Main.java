import java.util.Scanner;


/**
 * Implements the Caesar cipher encryption algorithm.
 * Each letter in the input is shifted by a fixed number of positions.
 * @author fardibonab
 */
class Caesars{
    /**
     * Method carries out encryption logic.
     * @param text users non encrypted message
     * @param shift the amount of shifts each character has to go through
     * @return result encrypted text as a string
     */
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        char[] chars = text.toCharArray();


        for (int i = 0; i < chars.length; i++) {
            char character = chars[i];
            if (Character.isLetter(character)) {
                // starting point. a = 97, A = 65 in ASCII
                char base = Character.isLowerCase(character) ? 'a' : 'A';

                //calculates the shifted ASCII value and transforms it out as a char
                //Example: char is 'a' (ASCII= 97), shift value = 3 -> (97 - 97) + 3 % 26 = 3 <=> 3 + 97 = 100 <=> char(100) = 'd'
                char shifted = (char) ((character - base + shift) % 26 + base);
                result.append(shifted);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }


}

/**
 * Entry point. Reads user input and prints the encrypted result.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please the message you wish to encrypt: ");
        String stringInput = scan.nextLine();
        System.out.println("Please enter the amount of shifts you wish: ");
        int amountOfShifts = scan.nextInt();
        String cipher = Caesars.encrypt(stringInput,amountOfShifts);
        System.out.println("Encrypted text: " + cipher);




    }
}