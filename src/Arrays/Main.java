package Arrays;

public class Main {
public static void main (String[] args){
    Arrayss arr = new Arrayss();
    int []numbers={1,2,3,4,5};
    int []numbers2=new int [5];
    //arr.update(numbers,2,8);
    //arr.delete(numbers,3);
    //arr.input(numbers2);
    arr.Traversal(numbers);
int result = arr.linearSreach(numbers,4);
if (result!=-1)
    System.out.println("The value found in  index "+result);
else
    System.out.println("The value dont found");
    //arr.ReverseTraversal(numbers);
    //System.out.println("the alem
    // ents are :");
    //for (int i = 0; i < numbers.length; i++) {
      //  System.out.println("Index ["+i+"]= "+numbers[i]);

    }
}


