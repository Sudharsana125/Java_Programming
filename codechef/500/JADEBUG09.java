// Problem: Welcome to the CodeChef AI Tutor
// Platform: codechef
// Contest: 500
// Rating/Difficulty: 500
// Language: Java
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/arrays-strings-sorting/PJA10/problems/JADEBUG09?tab=statement&utm_source=chatgpt.com
// Solved on: 2027-01-01T13:25:21.059Z

import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int x = sc.nextInt();
            int y = sc.nextInt();
            
            if(x>=y){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}