class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here

        int min = arr[0];
        int max =arr [0];

        for(int i=1;i< arr.length;i++)
        {
            if(max > arr[i])
            {
                max = arr[i];
            }

            if(min<arr[i])
            {
                min = arr[i];
            }

        }

        ArrayList<Integer> result = new ArrayList<>();
        result.add(max);
        result.add(min);

        return result;

    }
}
