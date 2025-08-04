// The question is to find the length of the largest subarray in which the absolute difference between any two elements is less or equal to 1. 

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// This main method is for representation purpose.
public class PickingNumbers {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(1);
        arr.add(2);
        arr.add(1);

        System.out.println("Max length subaray is : " + pickingNumbers(arr));
    }


// The solution begins here
     public static int pickingNumbers(List<Integer> a) {
        int maxLength = 0;
        
        HashMap<Integer, Integer> nums = new HashMap<>();
        
        for(int val1 : a) {
            int count = 0;
            for(int val2 : a) {
                if(val1 == val2)
                    count++;
            }
            nums.put(val1, count);
        }
        
        for(int val : nums.keySet()) {
            int length = nums.getOrDefault(val, 0) + nums.getOrDefault(val+1, 0);
            if(length > maxLength)
                maxLength = length; 
        }
        
        return maxLength;
    }

}
