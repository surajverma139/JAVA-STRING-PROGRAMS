package Book_Questions;

import java.util.Scanner;

class ReplaceVowels {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string ");
        String str = sc.nextLine();

        str = str.replaceAll("[AEIOUaeiou]", "*");
        System.out.println( str);Dheeraj
    }
}
