package Unicontests.EducationalCodeforcesRound13;

import java.util.Scanner;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int k = s.nextInt();

        System.out.println((int)Math.floor(((n / k) + 1) * k));
        s.close();
    }
}
