package Livecontests.CodeforcesRound946;

import java.util.*;
import java.util.stream.Collectors;

public class ProblemB {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for (int i = 0; i < t; i++) {
            int n = s.nextInt();
            String b = s.next();
            List<Character> sortedDigits = b.chars()
                    .distinct()
                    .sorted()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.toList());
            List<Character> reversedDigits = new ArrayList<>(sortedDigits.reversed());
            StringBuilder result = new StringBuilder();
            for (char c : b.toCharArray()) {
                result.append(reversedDigits.get(sortedDigits.indexOf((char) c)));
            }
            System.out.println(result.toString());
        }
    }
}