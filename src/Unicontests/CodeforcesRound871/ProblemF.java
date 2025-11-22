package Unicontests.CodeforcesRound871;

import java.util.*;

public class ProblemF {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for (int i = 0; i < t; i++) {
            int vertexes = s.nextInt();
            int edges = s.nextInt();
            Map<Integer, Integer> adjacentList = new HashMap<>();
            Map<Integer, Integer> occurrences = new HashMap<>();
            for (int j = 0; j < edges; j++) {
                int u = s.nextInt();
                int v = s.nextInt();
                adjacentList.put(u, adjacentList.getOrDefault(u, 0) + 1);
                adjacentList.put(v, adjacentList.getOrDefault(v, 0) + 1);
            }
            //System.out.println(adjacentList.values());

            for (int value : adjacentList.values()) {
                occurrences.put(value, occurrences.getOrDefault(value, 0) + 1);
            }

            //System.out.println(occurrences.values());
            List<Integer> res = new ArrayList<>(occurrences.values());
            Collections.sort(res);
            //System.out.println(res);
            if(res.size()!=3){
                System.out.println(res.get(0) - 1 + " " + (res.get(1) / (res.get(0) - 1) ));
            }
            else {
                System.out.println(res.get(1) + " " + res.get(2) / res.get(1));
            }
        }
    }
}
