package Book_Questions;

import java.util.Scanner;


public class FirstLetter {
    

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name ");
        String name = sc.nextLine();

        String words[] = name.split(" ");
        for (String w : words) {
            System.out.print(w.charAt(0) + " ");
        }
    }
}
