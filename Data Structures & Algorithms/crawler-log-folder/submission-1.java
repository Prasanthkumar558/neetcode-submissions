class Solution {
    public int minOperations(String[] logs) {
        
        return Arrays.stream(logs)
              .map(log -> log.equals("../") ? -1 : log.equals("./") ? 0 : 1)
              .reduce(0,(a,b) -> Math.max(0,a+b));
    }
}