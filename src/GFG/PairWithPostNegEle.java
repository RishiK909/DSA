package GFG;

import java.util.*;


/**
 * Doubt
 */
public class PairWithPostNegEle
{
    public static void main(String[] args)
    {

        PairWithPostNegEle obj = new PairWithPostNegEle();
        int arr[] = {1,-3,2,3,6,-1,-1,3};
        System.out.println(obj.posNegPair(arr));
    }

    public List<Integer> posNegPair(int[] arr)
    {
        HashSet<Integer> set = new HashSet<>();
        List<Integer> res = new ArrayList<>();

        for(int i : arr)
        {
            set.add(i);
        }

        Arrays.sort(arr);

        for(int num : arr)
        {
            if(num > 0 && set.contains(-num))
            {
                res.add(-num);
                res.add(num);
            }
        }

        return res;
    }
}
