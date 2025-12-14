import java.util.Scanner;

/**
 * Write a description of class tutorial here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tutorial
{ public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    
    int [] age; // declaring an array
    age = new int[5]; // constructing an array
    /*
    System.out.println(age.length); // lenth of an array
    age[0] = 10;
    age[1] = 20;
    age[2] = 30;
    age[3] = 40;
    age[4] = 50;
    int firstElement= age[0];
    System.out.println(firstElement);

    //*
    int [] ags= {5,10,15,20,25};
    int start= 0;
    int end= ags.length-1;
    for (int i=start; i<= end; i++)
    {
        System.out.println(ags[i]);
        
    }
    //*/
    
    int [] ags= {5,10,15,20,25};
    int start= ags.length-1;
    int end= 0;
    int max= 0;
    
    for (int i= start; i<=end;i++)
    {
       if (ags[i]>max)
       max= ags[i];
       }
    
    
    
    
    
    
    
}
    
    
}
