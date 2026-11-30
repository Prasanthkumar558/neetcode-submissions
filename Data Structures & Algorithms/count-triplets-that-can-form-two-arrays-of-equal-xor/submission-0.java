class Solution {
    public int countTriplets(int[] arr) {

        int[] prefix = new int[arr.length+1];
        int count = 0;

        for(int i=0; i<arr.length; i++){
            prefix[i+1] = prefix[i] ^ arr[i];
        }

        for(int i=0; i<arr.length; i++){
            for(int k=i+1; k<arr.length; k++){

                if(prefix[i] == prefix[k+1]){
                    count += k-i;
                }
            }
        }

        return count;
    }
}
