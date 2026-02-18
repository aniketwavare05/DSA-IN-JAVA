/*
*/
public class reverseA{
    public  static void ReverseA(int arr[]){
        int start = 0;
        int last = arr.length -1;

        while(start < last){
            // swap
            int temp = arr[last];
            arr[last] = arr[start];
            arr[start] =temp;
 
        }
        start++;
        last--;
        

    }
    public static void main(String[] args) {
        int arr[] = { 2,3,4,5,6};
        ReverseA(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("reverse Array is : "+arr[i]);
        }
    }
}
