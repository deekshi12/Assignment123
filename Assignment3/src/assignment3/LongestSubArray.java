package assignment3;

import java.util.*;

class LongestSubarray {
    public static void main(String[] args) {

        int arr[] = {1,2,3,1,1,1,1};
        int k = 3;

        int sum = 0, maxLen = 0;

        for(int i=0;i<arr.length;i++){

            sum = 0;

            for(int j=i;j<arr.length;j++){

                sum += arr[j];

                if(sum == k){
                    maxLen = Math.max(maxLen, j-i+1);
                }
            }
        }

        System.out.println("Length = " + maxLen);
    }
}