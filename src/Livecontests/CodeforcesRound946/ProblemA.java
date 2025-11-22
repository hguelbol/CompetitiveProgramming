package Livecontests.CodeforcesRound946;

import java.util.Scanner;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();

        for (int i = 0; i < t; i++) {
            int numOfOneByOneApps = s.nextInt();
            int numOfTwoByTwoApps = s.nextInt();

            System.out.println(Math.max(0, (int) Math.ceil((double) (((int) Math.ceil((double) numOfTwoByTwoApps / 2) * 15 - numOfTwoByTwoApps * 4 - numOfOneByOneApps) * -1) / 15)) + (int) Math.ceil((double) numOfTwoByTwoApps / 2));
        }

        s.close();
    }
}