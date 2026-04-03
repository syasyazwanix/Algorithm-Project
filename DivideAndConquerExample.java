public class DivideAndConquerExample {
// Main method to test
public static void main(String[] args) {
int[] arr = {3, 8, 2, 10, 5, 7};
int max = divideAndConquer(arr, 0, arr.length - 1);
System.out.println("Maximum value: " + max);
}
// Divide and Conquer function
public static int divideAndConquer(int[] arr, int left,int right){
// Base case: only one element
if (left == right) {
return arr[left];
}
// Divide
int mid = (left + right) / 2;
// Conquer
int leftMax = divideAndConquer(arr, left, mid);
int rightMax = divideAndConquer(arr, mid + 1, right);// Combine
return Math.max(leftMax, rightMax);
}
}
