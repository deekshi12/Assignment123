package assignment3;

class MissingNumber {
    public static void main(String[] args) {

        int arr[] = {1,2,3,5};
        int n = 5;

        int sum = n*(n+1)/2;
        int arrSum = 0;

        for(int x : arr)
            arrSum += x;

        System.out.println("Missing Number = " + (sum-arrSum));
    }
}