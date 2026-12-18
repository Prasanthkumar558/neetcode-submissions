class Solution {
    public String clearDigits(String s) {

        StringBuilder str = new StringBuilder();

        s.chars()
         .forEach(ch -> {
            char ch1 = (char) ch;
            if(Character.isDigit(ch1)){
                str.deleteCharAt(str.length()-1);
            }
            else{
                str.append(ch1);
            }
         });

         return str.toString();
    }
}
