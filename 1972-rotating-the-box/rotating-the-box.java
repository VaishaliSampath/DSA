class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int m = boxGrid.length;
        int n = boxGrid[0].length;
        char[][] res = new char[n][m];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                res[j][m-1-i] = boxGrid[i][j];
            }
        } 
        for(int i = 0; i < res[0].length; i++){
            int down = res.length - 1;
            for(int j = res.length - 1; j >= 0; j--){
                if(res[j][i] == '*'){
                    down = j - 1;
                }
                else if(res[j][i] == '#'){
                    res[j][i] = '.';
                    res[down][i] = '#';
                    down--;
                }
            }
        }
        return res;
    }
}