class Solution {
    public boolean isPathCrossing(String path) {
        
        HashSet<String> set = new HashSet<>();
        int[] directions = {0,0};
        set.add("0,0");

        return path.chars()
                   .mapToObj(ch -> (char) ch)
                   .anyMatch(ch -> {
                    
                    if(ch == 'N'){
                        directions[1]++;
                    }
                    else if(ch == 'S'){
                        directions[1]--;
                    }
                    else if(ch == 'E'){
                        directions[0]++;
                    }
                    else{
                        directions[0]--;
                    }

                    return !set.add(directions[0]+","+directions[1]);

                   });
    }
}