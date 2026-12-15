class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if (land[i][j] == 1){
                    int lastRow = i;
                    int lastCol = j;
                    while (lastCol+1<m && land[i][lastCol+1] == 1){
                        lastCol++;
                    }
                    while (lastRow+1<n && land[lastRow+1][j] == 1){
                        lastRow++;
                    }
                    result.add(new int[]{
                            i, j, lastRow, lastCol
                        });
                    for (int r =i;r<=lastRow;r++){
                        for (int c=j;c<=lastCol;c++){
                            land[r][c]=0;
                        }
                    }
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}