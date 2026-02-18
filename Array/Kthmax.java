
import java.util.PriorityQueue;

public class Kthmax {
    public static int kthMax(int nums[],int k){
        PriorityQueue pq = new PriorityQueue<>();
        
        for(int mx : nums) {
           pq.add(mx); 
           
           if(pq.size() > k){
            pq.poll();
           }
        }
        return (int) pq.peek();
    }
    public static void main(String[] args) {
        int nums[] = {3,2,1,5,6,4};
        int k =1;
       System.out.println(kthMax(nums,k));
    }
}
