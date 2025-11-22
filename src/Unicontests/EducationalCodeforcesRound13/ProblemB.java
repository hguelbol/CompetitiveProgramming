package Unicontests.EducationalCodeforcesRound13;

import java.util.Scanner;

public class ProblemB {
    private static boolean isLeapYear(int year) {
        return year%4==0&&(year%100!=0||year%400==0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        scanner.close();
        boolean xStatus = isLeapYear(x);
        int offset = 0;
        //Offset 0 vermeiden, da Startwert.
        //Offset%7==0 würde gleichen Wochentag
        //isLeapYear(x) == x Status heisst das neue x und der eigentliche Startwert x sind Schaltjahre
        while (offset == 0|| offset % 7 != 0 || isLeapYear(x) != xStatus) {
            x++;
            if(isLeapYear(x)){
                // Offset um 2 Tage, da Schaltjahr plus jährliches Offset um 1 <- 25.10.2024
                offset=offset+2;
            }
            else{
                // Offset um 1 Tag pro Jahr <- 25.10.2022 wäre Dienstag also würde unser Offset um 1 inkrementiert
                offset=offset+1;
            }
        }
        System.out.println(x);
    }
}