class Solution {
    public int[] luckyNumbers(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] ans = new int[rows * cols];
        int index = 0;
        int[] rowElements = new int[rows];
        int[] colElements = new int[cols];

        for(int i=0; i<rows; i++){
            rowElements[i] = getSmallestElementInRow(matrix,i);
        }

        for(int j=0; j<cols; j++){
            colElements[j] = getLargestElementInCol(matrix,j);
        }

        for(int i=0; i<rows; i++){

            for(int j=0; j<cols; j++){

                if(matrix[i][j] == rowElements[i] && matrix[i][j] == colElements[j]){
                    ans[index++] = matrix[i][j];
                }
            }
        }

        return Arrays.copyOf(ans,index);
    }

    private int getSmallestElementInRow(int[][] matrix, int row){
        
        int small = Integer.MAX_VALUE;

        for(int j=0; j<matrix[0].length; j++){
            small = Math.min(matrix[row][j],small);
        }

        return small;
    }

    private int getLargestElementInCol(int[][] matrix, int col){
        
        int large = Integer.MIN_VALUE;

        for(int i=0; i<matrix.length; i++){
            large = Math.max(matrix[i][col],large);
        }

        return large;
    }
}
