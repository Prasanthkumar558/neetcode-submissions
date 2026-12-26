class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        
        Map<Integer,Integer> map = new LinkedHashMap<>();
        List<Integer> list = new ArrayList<>();

        for(int num : arr1){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int[] ans = new int[arr1.length];
        int idx = 0;

        for(int i=0; i<arr2.length; i++){
            int freq = (int) map.get(arr2[i]);
            
            while(freq > 0){
                ans[idx++] = arr2[i];
                freq--;
            }

            map.remove(arr2[i]);
        }

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            int freq = entry.getValue();
            
            while(freq > 0){
                list.add(entry.getKey());
                freq--;
            }
        }

        Collections.sort(list);

        for(int num : list){
            ans[idx++] = num;
        }
        
        return ans;
    }
}