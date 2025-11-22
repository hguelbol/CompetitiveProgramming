package Unicontests.CodeforcesBetaRound80;

import java.util.*;

public class ProblemB {
    public static boolean[] visited;
    public static int[] originNodes;
    public static boolean cycle = false;
    public static int countDFS = 0;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int vert = s.nextInt();
        int edge = s.nextInt();
        List<Integer>[] edgeCount = new ArrayList[vert + 1];
        visited = new boolean[vert + 1];
        originNodes = new int[vert + 1];
        for (int i = 0; i <= vert; i++) {
            edgeCount[i] = new ArrayList<>();
        }
        for (int i = 0; i < edge; i++) {
            int u = s.nextInt();
            int v = s.nextInt();
            edgeCount[u].add(v);
            edgeCount[v].add(u);
        }
        String printMessage = "NO";
        originNodes[1] = -1;

        dfs(1, edgeCount);
        if (cycle && countDFS == vert && vert == edge) {
            printMessage = "FHTAGN!";
        }

        System.out.println(printMessage);
    }

    static void dfs(int v, List<Integer>[] edgeCount) {
        countDFS++;
        visited[v] = true;
        for (int u : edgeCount[v]) {
            if (!visited[u]) {
                originNodes[u] = v;
                dfs(u, edgeCount);
            } else if (u != originNodes[v]) {
                cycle = true;
            }
        }
    }
}
