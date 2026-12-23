class Solution {
    public int[] findErrorNums(int[] nums) {
        
        Map<Integer,Long> map = Arrays.stream(nums)
                                      .boxed()
                                      .collect(Collectors.groupingBy(
                                        Function.identity(),
                                        Collectors.counting()
                                      ));

        int duplicateNumber = map.keySet()
                                  .stream()
                                  .filter(key -> map.get(key) == 2)
                                  .findFirst()
                                  .orElse(-1);

        int missingNumber = IntStream.rangeClosed(1,nums.length)
                                     .filter(n -> !map.containsKey(n))
                                     .findFirst()
                                     .orElse(-1);
        return new int[]{duplicateNumber,missingNumber};
    }
}