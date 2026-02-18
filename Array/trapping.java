// trapping rain water  42

public class trapping {
    public static int treappedRainWater(int ht[]){
        int n = ht.length; 
        //calculate left max boundry
         int leftmax[] = new int[n];
         leftmax[0] = ht[0];
         for (int i = 1; i < n; i++) {
             leftmax[i] = Math.max(ht[i], leftmax[i-1]);
         }

        //calculate Right max boundry
        int rightmax[] = new int [n];
        rightmax[n-1] = ht[n-1];
        for (int j = n-2; j>=0; j--) {
            rightmax[j] = Math.max(ht[j],rightmax[j+1]); 
        }

        int trappedWater = 0;
        //loop
        for (int i = 0; i < n; i++){
            // waterLevel = min(left max, Right max )
            int waterLevel = Math.min(leftmax[i],rightmax[i]);
            // trapped water = waterlevel - ht 
            trappedWater += waterLevel - ht[i];
        }
        return trappedWater;
    } 
    public static void main(String[] args) {
        int ht[] = { 4,2,0,6,3,2,5};

        System.out.println(treappedRainWater(ht));
    }
}
