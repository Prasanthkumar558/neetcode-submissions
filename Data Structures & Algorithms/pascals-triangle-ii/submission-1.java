class Solution {
    public List<Integer> getRow(int rowIndex) {
        
        ArrayList<Integer> ans = new ArrayList<>();
        long val = 1;
        ans.add((int)val);

        for(int i=1; i<=rowIndex; i++){
            val = val * (rowIndex - i+1);
            val = val/i;
            ans.add((int)val);
        }

        return ans;
    }
}