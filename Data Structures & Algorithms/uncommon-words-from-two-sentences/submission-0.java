class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {

        HashMap<String, Integer> map = new HashMap<>();
        ArrayList<String> ans = new ArrayList<>();

        for(String str : s1.split(" ")){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        for(String str : s2.split(" ")){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        for(String key : map.keySet()){
            if(map.get(key) == 1){
                ans.add(key);
            }
        }

        return ans.toArray(String[]::new);
    }
}
