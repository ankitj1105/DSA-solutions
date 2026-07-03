package DSA.two_pointer;
//REVERSE AN INTEGER ARRAY USING FOR LOOP
/*public class Reverse_Array {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int S = 4;
    int[] arr = new int[S];
    int temp =0;
    for(int i =0;i<S;i++){
        arr[i]=sc.nextInt();}
    for(int left =0,right =S-1;left<right;left++,right--) {
        temp = arr[left];
        arr[left]=arr[right];
        arr[right]= temp;
    }
         for(int e :arr){
         System.out.print(e+" ");
        }
    }

}*/

//REVERSE AN INTEGER ARRAY USING WHILE LOOP
import java.util.*;
public class Reverse_Array {
    public static void main(String[]args){
        int[]arr = {7,8,9};
        int left =0;
        int right =arr.length-1;
        int temp =0;
        while(left<right){
           temp = arr[left];
           arr[left]=arr[right];
           arr[right]=temp;
           left++;right--;
        }
        for(int e :arr){
            System.out.print(e + " ");
        }
    }
}

