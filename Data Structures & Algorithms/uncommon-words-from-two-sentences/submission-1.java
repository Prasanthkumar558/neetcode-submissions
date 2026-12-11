class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {

        return Stream.concat(
                                Arrays.stream(s1.split(" ")),
                                Arrays.stream(s2.split(" "))                                
                            )
                     .collect(Collectors.groupingBy(word -> word,Collectors.counting()))
                     .entrySet()
                     .stream()
                     .filter(entry -> entry.getValue() == 1)
                     .map(Map.Entry::getKey)
                     .toArray(String[]::new);
    }
}
