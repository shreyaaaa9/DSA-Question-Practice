
class Solution {
    public int[][] flipAndInvertImage(int[][] mat) {

        int n = mat.length;

        // Step 1: Reverse each row
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n/2; j++) {

                int temp = mat[i][j];
                mat[i][j] = mat[i][n-1-j];
                mat[i][n-1-j] = temp;
            }
        }

        // Step 2: Invert the elements
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {

                if(mat[i][j] == 0) {
                    mat[i][j] = 1;
                } else {
                    mat[i][j] = 0;
                }
            }
        }

        return mat;
    }
}
