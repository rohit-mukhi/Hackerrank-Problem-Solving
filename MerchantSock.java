/*
Question: Given an array of sock colors where each number map to a unique color of a sock. The goal is to find how many pairs of same color socks are possible.
*/


import java.util.HashMap;

public class MerchantSock {
    public static void main(String[] args) {
        int numberOfpairs = 0;

        int[] arr = {1, 3, 1, 4, 1, 3, 2, 1, 2, 4, 4, 4 , 1};
        HashMap <Integer, Integer> pairs = new HashMap<>();
        
        for(int color : arr) {
            pairs.put(color, (pairs.getOrDefault(color, 0) + 1));
        }

        for(int count : pairs.values()) {
            numberOfpairs += count/2;
        }

        System.out.println(numberOfpairs);
    }
}

/*
Important notes:

The brute force approach has a time complexity of O(n^2). The above solution is the optimal solution which solves the problem in O(n) time, where n is the number of
elements in the socks array. 

The problem used the hashmap data structure. Hashmaps store unique values and they are mapped to some keys. The getOrDefault() method is used to get the default 
value of each key. It accepts two arguements. First is the key and second is a default value, if the value is not already present in the hashmap.
*/
//
