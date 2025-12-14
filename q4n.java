import java.util.Scanner;

/**
 * Write a description of class q4n here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4n
{ public static void main(String[] args){
    int[] values= {10,20,30,40,50};
    int sum=0;
    int length = values.length;
    for(int i=0; i<=values.length-1;i=i+1){
        sum= sum+values[i];
        
        
        
    }
    int avg = (sum/length);
    System.out.println("The sum is "+sum);
    System.out.println("The average is "+avg);
    
    
    Scanner input = new Scanner (System.in);
    System.out.println("input the length of array");
    int lth= input.nextInt();
    input.nextLine();
    int[] num= new int [length];
    System.out.println("Now pass the valuess of aaray");
    System.out.println();
    for(int i=0;i<num.length;i++){
        num[i]= input.nextInt();
        
        
        
        
        
    }
    System.out.println();
    for(int i=0;i<num.length;i++){
        System.out.println(""+num[i]);
        
    }
    
    
    
    
    
        
    

}
}