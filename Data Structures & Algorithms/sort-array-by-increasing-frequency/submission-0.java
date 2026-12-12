class Solution {

    public int[] frequencySort(int[] nums) {
        
        Map<Integer,Long> map = Arrays.stream(nums)
                                      .boxed()
                                      .collect(Collectors.groupingBy(
                                        java.util.function.Function.identity(),
                                        Collectors.counting()
                                      ));

        return Arrays.stream(nums)
                     .boxed()
                     .sorted(Comparator.comparingLong((Integer a) -> map.get(a))
                                       .thenComparing(Comparator.reverseOrder()))
                     .mapToInt(Integer::intValue)
                     .toArray();
                                    
    }
}