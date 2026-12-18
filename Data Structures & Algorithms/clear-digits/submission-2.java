class Solution {
    public String clearDigits(String s) {

        StringBuilder str = new StringBuilder();

        s.chars()
         .mapToObj(ch -> (char) ch)
         .forEach(ch -> {
        
            if(Character.isDigit(ch)){
                str.deleteCharAt(str.length()-1);
            }
            else{
                str.append(ch);
            }
         });

         return str.toString();
    }
}
