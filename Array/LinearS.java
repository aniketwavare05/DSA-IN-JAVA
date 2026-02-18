
public class LinearS{

   public static int LinearS(int nums[], int key){
          for (int i = 0; i < nums.length; i++) {
               if(nums[i] == key){
                return i;
               } 
          }
          return -1;
    }
    public static void main(String[] args) {    
  // Linear Search
   int nums[] = {2,4,6,8,10 ,1,23,45};
   int key = 50;

     int index = LinearS(nums, key);
     if(index == -1){
        System.out.println(" key not found ");
     }else{
        System.out.println("Key found at Index : " + index);
     }

    }
}
  
