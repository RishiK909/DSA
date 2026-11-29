package GFG;

public class MaxSumAfterKOp
{
    public static void main(String[] args)
    {
        int[] arr = {5, -2, 5, -4, 5, -12, 5, 5, 5, 20};
        int k = 4;

        MaxSumAfterKOp obj = new MaxSumAfterKOp();
        System.out.println(obj.maximizeSum(arr, k));
    }

    public int maximizeSum(int[] arr, int k) {

    int sum = 0;
    int min = Integer.MAX_VALUE;

    for (int i = 0; i < arr.length; i++) {

        if (arr[i] < 0) {
            arr[i] = Math.abs(arr[i]);
            k--;
        }

        sum += arr[i];

        min = Math.min(min, arr[i]);
    }

    if (k % 2 != 0) {
        sum = sum - (2 * min);
    }

    return sum;
}
}
