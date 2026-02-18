import java.util.HashSet;
public class pairsumofSorted{
    public static boolean sumOfSorted(int arr[],int tar){
        HashSet<Integer> set = new HashSet<>();
        for(int i =0;i<arr.length;i++){
           int value = tar - arr[i];

           if(set.contains(value)){
            return true ;
           }
           set.add(arr[i]);
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {11,15,6,8,9,10};
        int tar = 22;
        System.out.println(sumOfSorted(arr, tar));
    }
}
