package Book_Questions;

import java.util.Scanner;

class PalindromeWords {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence ");
        String str = sc.nextLine();

        String words[] = str.split(" ");
        for (String w : words) {
            String rev = new StringBuilder(w).reverse().toString();
            if (w.equals(rev)) {
                System.out.println(w);
            }
        }
    }
}
