package Livecontests.CodeforcesRound944;

import java.util.*;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Long n = s.nextLong();

        for(int i=0; i<n; i++) {
            Long a = s.nextLong();
            Long b = s.nextLong();

            System.out.println(Math.min(a,b)+" "+Math.max(a,b));}
    }
}
