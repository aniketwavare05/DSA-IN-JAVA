
//Longest sunArray with sum Divisible BY K
public class LongestsubA {
   
    public static int meth(int arr[],int k){
        int res =0;
        for (int i = 0; i < arr.length; i++) {
            int sum =0;
            for (int j = i; j < arr.length; j++) {
                 sum = (sum + arr[j]) % k;
                  
                if(sum == 0){
                    res=Math.max(res,j-1+1);
                }
            }
        }
        return res;
    }

   public static void main(String[] args) {
       int arr[]={2,7,6,1,4,1};
       int k =3;
       System.out.println(meth(arr, k)); 
    }
}
