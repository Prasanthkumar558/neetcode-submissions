class Solution {
    public List<String> removeSubfolders(String[] folder) {
        
        Stack<String> st = new Stack<>();
        List<String> ans = new ArrayList<>();
        Arrays.sort(folder);

        for(String file : folder){

            if(!st.isEmpty() && file.startsWith(st.peek() + "/")){
              continue;  
            }
            else{
                st.push(file);
            }
        }

        while(!st.isEmpty()){
            ans.add(st.pop());
        }

        Collections.reverse(ans);

        return ans;
    }
} 