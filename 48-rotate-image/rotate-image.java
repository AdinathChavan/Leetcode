class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length-1;

        for(int i=0; i<=n; i++){
            swap(i,matrix);
        }

        for(int i=0; i<=n; i++){
            for(int j=i+1; j<=n; j++){
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        
    }

    public void swap(int j, int[][] matrix){

        int left =0; 
        int right = matrix.length-1;

        while(left<right){
            int temp = matrix[left][j];
            matrix[left][j]=matrix[right][j];
            matrix[right][j]=temp;
            left++;
            right--;
        }
    }
}