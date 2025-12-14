import java.util.Scanner;

/**
 * Write a description of class q6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q6
{ public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    
    int [] [] marks= {{56,45},{89,64}};
    for (int i=0;i<2;i++){
    System.out.println("\t\t Nepali\t MAths");
    System.out.print("Student no "+(i+1)+":\t");
    for (int j=0;j<2;j++){
        System.out.print(marks[i][j]+"\t");
        
    }
    System.out.println();
    
    
    
}
}}
