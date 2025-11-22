package Livecontests.CodeforcesRound918;

import java.util.*;

public class ProblemB {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        for(int i=0; i<t;i++){
            String s1= s.next();
            String s2= s.next();
            String s3= s.next();
            if(s1.contains("?")&&s1.replace("?","").equals("CB")||s1.replace("?","").equals("BC")){
                System.out.println("A");
            }
            if(s2.contains("?")&&s2.replace("?","").equals("CB")||s2.replace("?","").equals("BC")){
                System.out.println("A");
            }
            if(s3.contains("?")&& s3.replace("?", "").equals("CB") || s3.replace("?", "").equals("BC")){
                System.out.println("A");
            }

            if(s1.contains("?")&&s1.replace("?","").equals("AB")||s1.replace("?","").equals("BA")){
                System.out.println("C");
            }
            if(s2.contains("?")&&s2.replace("?","").equals("AB")||s2.replace("?","").equals("BA")){
                System.out.println("C");
            }
            if(s3.contains("?")&& s3.replace("?", "").equals("AB") || s3.replace("?", "").equals("BA")){
                System.out.println("C");
            }

            if(s1.contains("?")&&s1.replace("?","").equals("AC")||s1.replace("?","").equals("CA")){
                System.out.println("B");
            }
            if(s2.contains("?")&&s2.replace("?","").equals("AC")||s2.replace("?","").equals("CA")){
                System.out.println("B");
            }
            if(s3.contains("?")&& s3.replace("?", "").equals("AC") || s3.replace("?", "").equals("CA")){
                System.out.println("B");
            }
        }
    }
}
