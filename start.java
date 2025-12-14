
/**
 * Write a description of class start here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class start
{ public static void main(String[] args){
    
    int [] [] matrix= {{1,2,3},{4,5,6},{7,8,9}};// index inside indes
    matrix = new int [2] [3];
    System.out.println(matrix [0] [1]);
    for( int i=0; i<=matrix.length-1;i++){
        //System.out.println( matrix[i]);
        for(int j=0; j<= matrix[i].length-1;j++)
        {
            System.out.print(matrix[i][j]);
            
            
        }
        System.out.println();
    }
    
    
    
}
}