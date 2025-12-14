import java.util.Scanner;

/**
 * Write a description of class askuser here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4
{ public static void  main(String[] args){
    int[] values= {10,20,30,40,50};
    int sum=0;
    int length = values.length;
    for(int i=0; i<=values.length-1;i=i+1){
        sum= sum+values[i];
        
        
        
    }
    int avg = (sum/length);
    System.out.println("The sum is "+sum);
    System.out.println("The average is "+avg);
    
    
    
    
        
        
        
    }
}

