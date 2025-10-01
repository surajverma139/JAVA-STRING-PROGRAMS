package Book_Questions;

import java.util.Scanner;

class Rearrange {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter naammmmm ");
        String name = sc.nextLine();

        String words[] = name.split(" ");
        System.out.println(words[2] + " " + words[0] + " " + words[1]);
    }
}
