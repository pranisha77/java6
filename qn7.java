
/**
 * Write a description of class qn6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class qn7
{
    public static void main(String[] args){
        String [] [] seats = {{"name1","name2","name3"},{null,null,null}};
        for(int i=0;i<2;i++){
            System.out.println("row"+(i+1)+"\t");
            for(int j=0;j<3;j++){
                if(seats[i][j]==null){
                    System.out.print("[empty]");
                    
                }else{
                    System.out.print(seats[i][j]+"\t");
                    
                    
                }
                System.out.println("\n");
                
                
            }
        }
        
        
    }
}