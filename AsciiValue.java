package Book_Questions;

import java.util.Scanner;

class AsciiValue {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = sc.nextLine();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            System.out.println( ch + " = " + (int) ch);
        }
    }
}
