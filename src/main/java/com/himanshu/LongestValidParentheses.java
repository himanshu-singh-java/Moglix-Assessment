package com.himanshu;

public class LongestValidParentheses {

    public int longestValidParentheses(String s){
        int n  = s.length();
        if(n == 0) return 0;

        int closing = 0, opening = 0, longest = 0;

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);

            if(ch == '('){
                opening++;
            }
            else{
                closing++;
            }

            if(closing > opening){
                closing = 0;
                opening = 0;
            }

            if(opening == closing){
                longest = Math.max(longest, (opening + closing));
            }
        }

        opening = 0;
        closing = 0;

        for(int i = n - 1; i >= 0; i--){
            char ch = s.charAt(i);

            if(ch == '('){
                opening++;
            }
            else{
                closing++;
            }

            if(opening > closing){
                closing = 0;
                opening = 0;
            }

            if(opening == closing){
                longest = Math.max(longest, (opening + closing));
            }
        }

        return longest;
    }


    public static void main(String[] args) {
        LongestValidParentheses solution = new LongestValidParentheses();

        System.out.println("Test 1 : " + solution.longestValidParentheses("(()"));
        System.out.println("Test 2 : " + solution.longestValidParentheses(")()())"));
        System.out.println("Test 3 : " + solution.longestValidParentheses(""));
    }
}
