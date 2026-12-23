// Problem: Fibonacci Number
// Platform: leetcode
// Contest: Easy
// Rating/Difficulty: Easy
// Language: Java
// Verdict: Accepted
// URL: https://leetcode.com/problems/fibonacci-number/submissions/2222999141/
// Solved on: 2026-12-23T04:17:01.339Z

class Solution {
    public int fib(int n) {
        if(n==0){
            return 0;
        }
        
        if(n==1){
            return 1;
        }
        return fib(n-1) + fib(n-2);
        
    }

}