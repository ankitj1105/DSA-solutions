
import java.util.*;
public class emr {
    //main function with return type list of list of integers
    public List<List<Integer>>permut(int[]nums){
        //store all permutations
        List<List<Integer>>result = new ArrayList<>();
        //track which numbers have already been used
        boolean[]used = new boolean[nums.length];
        //satrt recursion with empty permutation
        backtrack(nums,result,new ArrayList<>(),used);
        // return all the results
        return result;

    }
    //recursive function
    private void backtrack(int[]nums,
                           List<List<Integer>>result,
                           List<List<Integer>>current,
                           boolean[]used){
        //base case:
        //if current permutation contains all numbers
    }
}
