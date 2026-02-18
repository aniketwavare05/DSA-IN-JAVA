class ClassCount {
    public static int[] sort(int[] nums) {

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // find min and max
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        int[] count = new int[max - min + 1];

        // frequency count with offset
        for (int num : nums) {
            count[num - min]++;
        }

        int j = 0;

        // rebuild sorted array
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                nums[j++] = i + min;
                count[i]--;
            }
        }

        return nums;
    }

     public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] ={1,4,1,3,2,4,3,7};
        //int arr[]= {3, -1};
        sort(arr);
        printArr(arr);
    }
}
