package Book_Questions;

import java.util.Scanner;

class Acronym {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence ");
        String str = sc.nextLine();

        String words[] = str.split(" ");
        String result = "";
        for (String w : words) {
            result += w.charAt(0);
        }
        System.out.println(result);
    }
}
