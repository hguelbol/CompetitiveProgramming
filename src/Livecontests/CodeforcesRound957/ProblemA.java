package Livecontests.CodeforcesRound957;
import java.util.*;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for(int i=0;i<n;i++){
            List<Integer> vals = new ArrayList<>();

            int a = s.nextInt();
            int b = s.nextInt();
            int c = s.nextInt();
            vals.add(a);
            vals.add(b);
            vals.add(c);

            int inc = 5;
            while (inc>0) {
                Collections.sort(vals, Comparator.naturalOrder());
                a = vals.get(0)+1;
                vals.set(0,a);
                inc--;
            }
            System.out.println(vals.get(0)*vals.get(1)*vals.get(2));
        }
    }
}