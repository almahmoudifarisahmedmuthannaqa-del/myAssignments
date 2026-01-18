package Arrays;

import org.w3c.dom.traversal.DocumentTraversal;

import java.security.DrbgParameters;
import java.util.Scanner;

public class Arrayss {
    public void Traversal(int []fares) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("The Elemants are ");
        for (int i = 0; i < fares.length; i++) {
            System.out.println("index ["+i+"] =  "+fares[i]);


        }

    }
    public void ReverseTraversal(int[]fares){
        System.out.println("the ReversTraversal Elements  are :");
        for (int i=fares.length-1; i<0 ; i--) {
            System.out.println("index [  ="+i+"]   ="+fares[i]);
        }
    }
    public void input(int []fares){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter "+fares.length+"numbers");
        for (int i = 0; i < fares.length; i++) {
            fares[i]= in.nextInt();


        }
    }

    public void update(int[]fares, int index , int value){
        if (index<0 || index>=fares.length)
            System.out.println("The index not found");
        else
          fares[index]=value;
    }
    public void delete(int []fares,int index){
        if(index<0 || index>=fares.length)
            System.out.println("The index not found");
        else
            fares[index]=0;
    }
    public int linearSreach(int[]fares,int value){
        for (int i = 0; i < fares.length; i++) {
            if (value ==fares[i])
                return i;
        }
        return -1;
    }

}
