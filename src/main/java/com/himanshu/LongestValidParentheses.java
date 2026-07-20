package com.himanshu;

public class LongestValidParentheses {

    public int longestValidParentheses(String s){

        return 0;
    }



    public static void main(String[] args) {
        LongestValidParentheses solution = new LongestValidParentheses();

        System.out.println("Test 1 : " + solution.longestValidParentheses("(()"));
        System.out.println("Test 2 : " + solution.longestValidParentheses(")()())"));
        System.out.println("Test 3 : " + solution.longestValidParentheses(""));
    }
}
