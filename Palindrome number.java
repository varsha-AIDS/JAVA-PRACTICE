class Solution {
    public boolean isPalindrome(int n) {
        // code here

        long target = Math.abs((long) n);
        long temp = target;
        long rev = 0;

        while (temp > 0) {
            long rem = temp % 10;
            rev = rev * 10 + rem;
            temp /= 10;
        }

        return rev == target;
    }
}


