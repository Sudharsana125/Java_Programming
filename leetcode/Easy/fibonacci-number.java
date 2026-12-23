// Problem: Fibonacci Number
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/fibonacci-number/
// Solved on: 2026-12-23T04:16:50.090Z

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