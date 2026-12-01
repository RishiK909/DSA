package GFG;

import java.util.ArrayList;
import java.util.Arrays;

public class ClosetPairSum
{
    public static void main(String[] args)
    {

        ClosetPairSum cps = new ClosetPairSum();
        int[] arr = {5,2,7,4,1};
        int target = 10;
        System.out.println(cps.sumClosest(arr,target));

    }

    public ArrayList<Integer> sumClosest(int[] arr, int target)
    {
        // code here

        Arrays.sort(arr);

        int minDiff = Integer.MAX_VALUE;
        int sum = 0;

        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0;
        int j = arr.length - 1;

        while (i < j)
        {
            sum =  arr[i] + arr[j];

            int diff = Math.abs(sum-target);

            if(diff < minDiff)
            {
                minDiff = diff;
                ans.clear();
                ans.add(arr[i]);
                ans.add(arr[j]);
            }

            if(sum < target)
            {
                i++;
            }

            else
            {
                j--;
            }
        }

        return ans;

    }
}
