package GFG;

public class SwapAdjacentInArray
{
    public static void main(String[] args)
    {
       SwapAdjacentInArray obj = new SwapAdjacentInArray();
       int[] arr = {1,2,3,4,5};
       obj.swapElements(arr);
    }

    public void swapElements(int[] arr)
    {
        // code here
        int n = arr.length;
        int j = 2;
        for(int i=0;i<n-2;i++)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j++;
        }

        System.out.println(arr);
    }
}
