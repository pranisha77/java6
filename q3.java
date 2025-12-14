import java.util.Scanner;

/**
 * Write a description of class q2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3

{ public static void main(String[] args){
    String [] names = {"ram", "hari", "diya", "siya", "Riya"};
    for(int i=0; i<= names.length-1;i++){
        System.out.print(names[i]);
        
        
    } 
    System.out.println();
    Scanner sc= new Scanner(System.in);
    System.out.println("Choose the index to change");
    int index= sc.nextInt();
    sc.nextLine();
    System.out.println("Input value to be changed");
    String val= sc.nextLine();
    System.out.println("The third element is "+names[2]);
    names[index]= val;
    System.out.println(names[index]);
    System.out.println();
    for (int i=0; i<=names.length-1;i++){
        System.out.println(names[i]);
        
    }
    
    
    
    
}

}