class Solution {
    public boolean isPalindrome(int x) {
        
        if(x < 0) return false;

        String str = String.valueOf(x);

        return IntStream.range(0,str.length())
                        .allMatch(i -> str.charAt(i) == str.charAt(str.length()-i-1));
    }
}