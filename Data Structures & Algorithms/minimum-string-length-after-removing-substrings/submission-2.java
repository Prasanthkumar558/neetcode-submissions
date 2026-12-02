class Solution {
    public int minLength(String s) {

        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<s.length(); i++){
            int ch = s.charAt(i) - 'A';
            boolean deleted = false;
            
            if(!stack.isEmpty() && stack.peek() == ch - 1  
                && (ch == 1 || ch == 3)){
                stack.pop();
                // deleted = true;
            }
            else{
                int c = s.charAt(i) - 'A';
                stack.push(c);
            }
        }

        return stack.size();
    }
}
