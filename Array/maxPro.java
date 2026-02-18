public class maxPro {

    public static int getProduct(int arr[]){
        int pref =1;
        int suf = 1;
        int n = arr.length;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<n; i++) {
            if(pref == 0){
                pref =1;
            }
            if(suf == 0){
                suf = 1;
            }
        
            pref = pref  * arr[i];
            suf = suf * arr[n- i -1];
             max = Math.max(max,Math.max(pref,suf));
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = {-2,0,-1};
       System.out.println(getProduct(arr)); 
    }
}
