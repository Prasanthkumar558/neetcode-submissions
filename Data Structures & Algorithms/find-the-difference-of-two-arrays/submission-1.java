class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        
        Set<Integer> set1 = Arrays.stream(nums1)
                                  .boxed()
                                  .collect(Collectors.toSet());
        Set<Integer> set2 = Arrays.stream(nums2)
                                  .boxed()
                                  .collect(Collectors.toSet());
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        ans.add(new ArrayList<>());

        for(int i=0; i<nums1.length; i++){
            int num1 = nums1[i];
            if(!set2.contains(num1)){
                if(!ans.get(0).contains(num1))
                    ans.get(0).add(num1);
            }
        }

        for(int i=0; i<nums2.length; i++){
            int num2 = nums2[i];
            if(!set1.contains(num2)){
                if(!ans.get(1).contains(num2))
                    ans.get(1).add(num2);
            }
        }

        return ans;
    }
}