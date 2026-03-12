package assignment3;

import java.util.*;

class TwoSum {
    public static void main(String[] args) {

        int arr[] = {2,7,11,15};
        int target = 9;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){

            int diff = target - arr[i];

            if(map.containsKey(diff)){
                System.out.println("Pair found: " + diff + " " + arr[i]);
            }

            map.put(arr[i], i);
        }
    }
}