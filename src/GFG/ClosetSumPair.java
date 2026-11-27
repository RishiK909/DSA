package GFG;

import java.util.ArrayList;

public class ClosetSumPair
{
    public static void main(String[] args)
    {
        int[] arr1 = {1,4,5,7};
        int[] arr2 = {10,20,30,40};
        int x = 32;

        ArrayList<Integer> pair = findClosestPair(arr1, arr2, x);
        System.out.println(pair);
    }

    public static ArrayList<Integer> findClosestPair(int arr1[], int arr2[], int x)
    {
        // code here

        /**
         * Approach first TLE
         */

        /*ArrayList<Integer> pair = new ArrayList<>();
        int nearest = Integer.MAX_VALUE;
        int ans1 = 0;
        int ans2 = 0;


        for(int i = 0; i < arr1.length; i++)
        {
            for(int j = 0; j < arr2.length; j++)
            {
                int sum = arr1[i] + arr2[j];
                int closer = Math.abs(sum - x);

                if(closer < nearest)
                {
                    nearest = closer;
                    ans1 = arr1[i];
                    ans2 = arr2[j];
                }
            }
        }

        pair.add(ans1);
        pair.add(ans2);

        return pair;*/

        ArrayList<Integer> pair = new ArrayList<>();

        int nearest = Integer.MAX_VALUE;
        int ans1 = 0;
        int ans2 = 0 ;

        int i = 0;
        int j= arr2.length -1;


        while (i < arr1.length && j >= 0) {

            int sum = arr1[i] + arr2[j];
            int closer = Math.abs(sum - x);

            if (closer < nearest) {
                nearest = closer;
                ans1 = arr1[i];
                ans2 = arr2[j];
            }
            if(sum < x)
            {
                i++;
            } else if (sum > x) {
                j--;
            }
            else {
                break;
            }

        }


        pair.add(ans1);
        pair.add(ans2);

        return pair;
    }
}
