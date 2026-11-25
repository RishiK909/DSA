package GFG;

public class ClosetInSortedArray
{
    public static void main(String[] args)
    {
        int[] arr = {6, 8, 8, 8, 9, 11, 13, 13, 15, 18, 19};
        int k = 10;
        int closest = findClosest(arr, k);
        System.out.println(closest);
    }

    public static int findClosest(int[] arr, int k)
    {
        // code here
        int minIndex =  Integer.MAX_VALUE;
        int closest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
            int val = Math.abs(arr[i] - k);
            if (val < minIndex || (val == minIndex && arr[i] > closest)) {
                minIndex = Math.min(minIndex, val);
                closest = Math.max(arr[i], closest);
            }
        }

        return closest;
    }
}
