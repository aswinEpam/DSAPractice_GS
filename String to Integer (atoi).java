class Solution {
    private int getNumber(char c) {
        return c - '0';
    }
    public int myAtoi(String s) {
        if(s == null || s.length() == 0) {
            return 0;
        }
        int i = 0;
        long res = 0;
        int sign = 1;
        int lowerLimit = Integer.MIN_VALUE;
        int upperLimit = Integer.MAX_VALUE;
        while(i < s.length() && s.charAt(i) == ' ') {
            i++;
        }
        if(i == s.length()) return 0;
        if(s.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if(s.charAt(i) == '+') {
            i++;
        }

        while(i < s.length() && Character.isDigit(s.charAt(i))) {
            int n = getNumber(s.charAt(i));
            res = res * 10 + n;
            if(sign * res <= lowerLimit) return lowerLimit;
            if(sign * res >= upperLimit) return upperLimit;
            i++;
        }
        return (int) (sign * res);
    }
}