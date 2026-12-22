class Solution {
    public int maxNumberOfBalloons(String text) {
        
        Map<Character,Long> freq = text.chars()
                                     .mapToObj(ch -> (char) ch)
                                     .collect(Collectors.groupingBy(
                                        Function.identity(),
                                        Collectors.counting()
                                     ));


        return (int) Math.min(

            Math.min(
                Math.min(freq.getOrDefault('b',0L),freq.getOrDefault('a',0L)),
                freq.getOrDefault('n',0L)
            ),
            Math.min(freq.getOrDefault('l',0L)/2,freq.getOrDefault('o',0L)/2)
        );
    }
}