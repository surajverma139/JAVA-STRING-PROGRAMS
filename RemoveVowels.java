package Book_Questions;

import java.util.Scanner;

class RemoveVowels {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word or sentence ");
        String str = sc.nextLine();

        // Remove vowels
        String newStr = str.replaceAll("[AEIOUaeiou]", "");

        System.out.println("String without vowels: " + newStr);
    }
}
