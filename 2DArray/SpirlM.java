public class SpirlM {
     public static void spiralMatrix(int mat[][]){
        int stRow = 0;
        int edRow = mat.length -1;
        int stCol = 0;
        int edCol = mat[0].length-1;
        
        while(stRow <= edRow && stCol <=edCol){
        // top
        for (int j = stCol; j <= edCol; j++) {
            System.out.print(mat[stRow][j]+" ");
        }
        //right
        for (int i = stRow+1; i <= edRow; i++) {
            System.out.print(mat[i][edCol]+" ");
        }    
        //bottom
        for (int j = edCol-1; j >= stCol; j--) {
           
           if(stRow == edRow){
            break;
           } 
           System.out.print(mat[edRow][j]+" ");
        }
        //left
        for (int i =edRow-1; i >= stRow +1 ; i--){
           if(stCol == edCol){
             break;
           }
            System.out.print(mat[i][stCol]+" ");
        }
        stCol++;
        stRow++;
        edCol--;
        edRow--;
        } 
        System.out.println();
    }
    public static void main(String[] args) {
        int mat[][] = {{1,2,3,4},
                       {5,6,7,8},
                       {9,10,11,12},
                       {13,14,15,16},};

        spiralMatrix(mat);
    }
}
