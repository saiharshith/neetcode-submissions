class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length,temp;
        
        for(int i=0;i<n/2;i++){
            for(int j=i+1;j<n-1-i;j++){
                temp=matrix[i][j];
                matrix[i][j]=matrix[j][n-1-i];
                matrix[j][n-1-i]=temp;

                temp=matrix[i][j];
                matrix[i][j]=matrix[n-1-i][n-1-j];
                matrix[n-1-i][n-1-j]=temp;

                temp=matrix[i][j];
                matrix[i][j]=matrix[n-1-j][i];
                matrix[n-1-j][i]=temp;
            }

            temp=matrix[i][i];
            matrix[i][i]=matrix[n-1-i][i];
            matrix[n-1-i][i]=matrix[n-1-i][n-1-i];
            matrix[n-1-i][n-1-i]=matrix[i][n-1-i];
            matrix[i][n-1-i]=temp;
        }
    }
}
