

// sorted and rotatary aaray serach
public class Sorting {

    public static int searchrotatedA(int arr[],int tar, int si,int ei ){
       //base
       if(si > ei){
        return -1;
       }
       // kaam 
       int mid = si + (ei-si)/2;
      
       // case found
       if(arr[mid] == tar){
        return mid;
       }

       // mid on L1
       if(arr[si] <= arr[mid]){
         // case 1:left
         if(arr[si] <= tar && tar <= arr[mid]){
            return searchrotatedA(arr, tar, si,mid-1);
         }else{
            //case b: right
             return searchrotatedA(arr, tar, mid+1, ei);
         } 
         
         // id on L2
       }else{
        // case c: left
         if(arr[mid] <= tar && tar <= arr[si]){
             return searchrotatedA(arr, tar, mid+1, ei);
         }
         // case d: right
         else{
           return searchrotatedA(arr, tar, si, mid-1);
         }
       }
    }
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int tar = 0;
     
        int tarIdx = searchrotatedA(arr, tar, 0, arr.length-1);
        System.out.println(tarIdx);
    }
}
