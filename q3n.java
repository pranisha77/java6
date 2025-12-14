import java.util.Scanner;

/**
 * Write a description of class q3n here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3n
{ public static void  main(String[] args){
    String [] names = {"ram", "hari", "diya", "siya", "Riya"};
    Scanner input= new Scanner(System.in);
    System.out.println("Ask for any index between (0-4)");
    int idx= input.nextInt();
    input.nextLine();
    System.out.println("pass value for that index");
    String value = input.nextLine();
    names[idx]= value;
    System.out.println(names[idx]);
    
    System.out.println("Ask for array length");
    int len = input.nextInt();
    int[] arr1= new int [len];
    
    
    for (int i=0; i<arr1.length; i++){
        System.out.println("pass value for that index");
        arr1[i]= input.nextInt();
        
        
    }
    
        
        
        
    }
    
    
}
