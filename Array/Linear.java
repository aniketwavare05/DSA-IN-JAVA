
public class Linear{

    public static int LinearS(int nums[], int key){
          for (int i = 0; i < nums.length; i++) {
               if(nums[i] == key){
                return i;
               } 
          }
          return -1;
    }
    public static void main(String[] args) {
       // creation an array
        // int marks[] = new int[50];
        // int nums[] ={ 1,2,3};
        // String str []={"apple","mango", "banana"};

        
  // Linear Search
  int nums[] = {2,4,6,8,10,1,23,45};
  int key = 10;

     int index = LinearS(nums, key);
     if(index == -1){
        System.out.println("not found index");
     }else{
        System.out.println("Ket found at Index : "+index);
     }

    }
}  
