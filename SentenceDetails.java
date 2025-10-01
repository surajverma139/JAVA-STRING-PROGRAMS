package Book_Questions;

import java.util.Scanner;

class SentenceDetails {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence ");
        String str = sc.nextLine();

        if(str.endsWith(".")) {
            str = str.substring(0, str.length() - 1);
        }
        String words[] = str.split("\\s+");  
        int wordCount = words.length;

        int letterCount = 0;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isLetter(str.charAt(i))) {
                letterCount++;
            }
        }

        System.out.println( wordCount);
        System.out.println( letterCount);
    }
}

