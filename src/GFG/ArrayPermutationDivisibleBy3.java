package GFG;

public class ArrayPermutationDivisibleBy3
{
    public static void main(String[] args)
    {
        int[] arr = {50,90,40};
        ArrayPermutationDivisibleBy3 permutation = new ArrayPermutationDivisibleBy3();
        System.out.println(permutation.isPossible(arr));
    }

    public boolean isPossible(int[] arr) {
        // code here

        int sum = 0;

        for(int i = 0; i < arr.length; i++)
        {
            int num = arr[i];

            while(num > 0)
            {
                sum += num % 10;
                num = num / 10;
            }
        }

        return sum % 3 == 0;
    }

}
