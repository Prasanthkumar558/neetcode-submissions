class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        
        Set<Integer> set1 = Arrays.stream(nums1)
                                  .boxed()
                                  .collect(Collectors.toSet());
        Set<Integer> set2 = Arrays.stream(nums2)
                                  .boxed()
                                  .collect(Collectors.toSet());
        
        List<Integer> list1 = Arrays.stream(nums1)
                                    .distinct()
                                    .filter(num -> !set2.contains(num))
                                    .boxed()
                                    .collect(Collectors.toList());
        
        List<Integer> list2 = Arrays.stream(nums2)
                                    .distinct()
                                    .filter(num -> !set1.contains(num))
                                    .boxed()
                                    .collect(Collectors.toList());
        return Arrays.asList(list1,list2);
    }
}