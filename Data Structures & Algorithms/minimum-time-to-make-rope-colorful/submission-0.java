class Solution {
    public int minCost(String colors, int[] neededTime) {

        int minTime = 0;
        int i=0;

        while(i < colors.length()){
            char ch = colors.charAt(i);
            PriorityQueue<Integer> pq = new PriorityQueue<>();

            while(i < colors.length() && ch == colors.charAt(i)){
                pq.add(neededTime[i]);
                i++;
            }

            while(pq.size() > 1){
                minTime += pq.poll();
            }
        }

        return minTime;
    }
}
