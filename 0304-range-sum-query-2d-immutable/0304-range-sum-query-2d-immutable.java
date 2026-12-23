class NumMatrix {
    int [][] pref;
    int [][] matrix;

    public NumMatrix(int[][] matrix) {
        int row=matrix.length;
        int col=matrix[0].length;
        pref=new int[row][col];
        for(int r=0;r<row;r++){
            int rowsum=0;
            for(int c=0;c<col;c++){
                rowsum+=matrix[r][c];
                int above=0;
                if(r>0){
                    above=pref[r-1][c];
                }
                pref[r][c]=rowsum+above;
            }
        }
        
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
      
        int total=pref[row2][col2];int top=0,left=0;
        if(row1>0)
        top=pref[row1-1][col2];
      
        if(col1>0)
        left=pref[row2][col1-1];
        
        int corner=0;
        if(row1>0&&col1>0)
        corner=pref[row1-1][col1-1];
        
        return total-top-left+corner;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */