class NumMatrix {
        int[][] cp;
    public NumMatrix(int[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        cp=new int[row+1][col+1];
        for(int r=0;r<row;r++){
            int ps=0;
            for(int c=0;c<col;c++){
                ps=ps+matrix[r][c];
                cp[r+1][c+1]=ps+cp[r][c+1];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        return cp[row2+1][col2+1]-cp[row1][col2+1]-cp[row2+1][col1]+cp[row1][col1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */