package Livecontests.CodeforcesRound913;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();

        for (int i = 0; i < t; i++) {
            String pos = s.next();
            int column = pos.charAt(0) - 'a' + 1;
            int row = pos.charAt(1) - '0';

            List<String> res = new ArrayList<>();


            for (int k = 1; k <= 8; k++) {
                if (k != column) {
                    res.add((char)('a' + k - 1) + "" + row);
                }
            }


            for (int k = 1; k <= 8; k++) {
                if (k != row) {
                    res.add(pos.charAt(0) + "" + k);
                }
            }


            for (String move : res) {
                System.out.println(move);
            }
        }
    }
}
