package Unicontests.CROC2016;

import java.util.Scanner;

public class ProblemA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String bessie = s.next().concat(new StringBuilder(s.next()).reverse().toString()).replace("X","");
        String elsie = s.next().concat(new StringBuilder(s.next()).reverse().toString()).replace("X","");

        if(possibleConfig(bessie)== possibleConfig(elsie)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }

    public static boolean possibleConfig(String s){
        if(s.equals("ABC")){
            return true;
        }
        else if(s.equals("CAB")){
            return true;
        }
        else if(s.equals("BCA")){
            return true;
        }
        return false;
    }
}