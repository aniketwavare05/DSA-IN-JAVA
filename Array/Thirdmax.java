import java.util.Arrays;
public class Thirdmax {
    public static int getmax(int []arr){
        Arrays.sort(arr);
        int count =1;
        for(int i =arr.length-1;i>0;i--){
            if(arr[i] != arr[i-1]){
                count++;
            
                if(count == 3){
                    return arr[i-1];
                }
            }

        }
        return arr[arr.length-1];
    }
    public static void main(String[] args) {
        int arr[] = {3,2,1};
        System.out.println(getmax(arr));
    }
}
