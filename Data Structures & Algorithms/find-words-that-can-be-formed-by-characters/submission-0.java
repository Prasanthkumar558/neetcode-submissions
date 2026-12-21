class Solution {
    public int countCharacters(String[] words, String chars) {
        
        Map<Character,Long> freq = chars.chars()
                                        .mapToObj(ch -> (char) ch)
                                        .collect(Collectors.groupingBy(
                                            Function.identity(),
                                            Collectors.counting()
                                        ));

        return Arrays.stream(words)
                     .filter(word -> {

                        Map<Character,Long> temp = word.chars()
                                                       .mapToObj(ch -> (char) ch)
                                                       .collect(Collectors.groupingBy(
                                                        Function.identity(),
                                                        Collectors.counting()
                                                       ));

                        return temp.entrySet()
                                   .stream()
                                   .allMatch(entry -> 
                                     entry.getValue() <= freq.getOrDefault(entry.getKey(),0L)
                                   );
                     })
                     .map(String::length)
                     .reduce(0,(a,b) -> a+b);
    }
}