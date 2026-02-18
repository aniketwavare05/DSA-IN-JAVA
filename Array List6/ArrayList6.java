import java.util.ArrayList;
import java.util.Collections;
// public class ArrayList6 {
//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     ArrayList<Integer> List=new ArrayList<>();
//     List.add(45);// add element
//     List.add(18);
//     List.add(07);
//     List.add(63);
//     List.add(17);
 
//     // System.out.println(List);// print the list
//     // System.out.println(List.get(2));// Get element
//     // System.out.println((int)List.remove(2));//Remove element
//     // System.out.println((int)List.set(3, 10)); // set the element
//     // System.out.println(List.contains(1)); // containes the element
//     // System.out.println(List);
//     // System.out.println(List.size());

//     for (int i = 0; i < List.size(); i++) {
//         //System.out.print(List.get(i)+" ");
//     }

//     // reverse list
//     for (int i = List.size()-1; i>=0; i--) {
//         //System.out.print(List.get(i)+" ");
//     }
//     System.out.println();

//     //Swap the specific array 
//     int arr[]={12,34,56,76,45,23,07};
//     for (int i = 0; i < arr.length; i++) {
//      // System.out.print(arr[i]+" ");
        
//     }
//     swap(arr,0,2);

//      //System.out.println(Arrays.toString(arr));

//    // max element
//    int max = Integer.MIN_VALUE;
//    for(int i=0;i<List.size();i++){
//      if(max < List.get(i)){
//          max = List.get(i);
//      }
//    }
//    //System.out.println("max element: "+max);
  
//    // print ascending order  
//    Collections.sort(List);
//    //System.out.println(List);

//    // desending order
//    Collections.sort(List,Collections.reverseOrder()); // comparator -fnx -difined logic
//    //System.out.println(List);
    
//    ArrayList<Integer> ht=new ArrayList<>();
//    ht.add(1);
//    ht.add(8);
//    ht.add(6);
//    ht.add(2);
//    ht.add(5);
//    ht.add(4);
//    ht.add(8);
//    ht.add(3);
//    ht.add(7);

//    System.out.println(MostWater(ht));
   
   

//   }
//     static void swap(int [] arr,int index1,int index2){
//       int temp = arr[index1];
//       arr[index1]=arr[index2];
//       arr[index2]=temp;
//     }
   
//    // Container with Most Water
//    public static int MostWater(ArrayList<Integer>ht ){
//       int maxWater =0;
      
//       // Bruth force
//       // for (int i = 0; i < ht.size(); i++) {
//       //     for (int j =i+1; j < ht.size(); j++) {
//       //         int height = Math.min(ht.get(i), ht.get(j)); 
//       //         int width = j-i;  
//       //         int currWater=height * width;
//       //         maxWater=Math.max(maxWater, currWater);
//       //     }  
//       // }
//       // return  maxWater;
      
//       // 2 Pointer 
//       int lp=0;
//       int rp=ht.size()-1;

//      while(lp < rp){
//       // calculate area
//       int height= Math.min(ht.get(lp),ht.get(rp));
//       int widht= rp-lp;
//       int currWater=height * widht;
//       maxWater=Math.max(maxWater,currWater);
      
//       // update ptr
//       if(ht.get(lp) < ht.get(rp)){
//         lp++;
//       }else{
//         rp--;
//       }

//      }
//      return maxWater;

//    }
//  }
 

public class ArrayList6{
  // Pair Sum 1
   public static boolean PairSum1(ArrayList<Integer> sum,int target){
     for (int i = 0; i < sum.size(); i++) {
         for (int j = i+1; j < sum.size(); j++) {
           if(sum.get(i) + sum.get(j) == target ) {
             return true;
           }  
         }

     }
     return false;
   }
  // Pair Sum1 => 2 pointer approach
  public static boolean Pairsum1(ArrayList<Integer> sum,int target){
      int lp=0;
      int rp=sum.size()-1;

      while(lp != rp){
        if(sum.get(lp) + sum.get(rp) == target){
          return true;
        }
        if(sum.get(lp) + sum.get(rp) < target){
          lp++;
        }else{
          rp--;
        }
        
      }
      return false;
  }
  
  // public static boolean pairSum2(ArrayList<Integer> sum,int target){
  //   int  bp =-1;
  //   for (int i = 0; i < sum.size(); i++) {
  //       if(sum.get(i) > sum.get())
  //   }
  // } 

// 
  public static boolean Monotoic(ArrayList<Integer> List){
    boolean inc=true;
    boolean dec=true;   
    for (int i = 0; i < List.size()-1; i++) {
            if(List.get(i) > List.get(i+1)){
              inc = false; 
            }
            if(List.get(i) < List.get(i+1)){
              dec = false;
            }
           
       }return inc || dec;
   }

  public static ArrayList<Integer>Lonely(ArrayList<Integer> List){
    Collections.sort(List);
     ArrayList<Integer> num=new ArrayList<>();
    for (int i = 1; i < List.size()-1; i++) {
          if(List.get(i-1)+1 < List.get(i) && List.get(i) <List.get(i+1) ){
            num.add(List.get(i));
          }
          if(List.size() == 1){
            num.add(List.get(0));
          }
          
          if(List.size() > 1){
            if(List.get(0)+ 1 < List.get(1)){
              num.add(List.get(0));
            }
          }

          if(List.get(List.size()-2)+1 < List.get(List.size()-1)){
            num.add(List.get(List.size() -1));
          }
     }
     return num;
  }

  public static int MostFerquentN(ArrayList<Integer> nums,int key){
    int result[] =new int[1000];
     for (int i = 0; i < nums.size()-1; i++) {
         if(nums.get(i) == key){
          result[nums.get(i+1)-1]++;
         }
     }
     int max=Integer.MIN_VALUE;
     int count=0;
     for (int j = 0; j < 1000; j++) {
         if(result[j] > max){
             max = result[j];
             count = j+1;
         }
     } 
     return count;
  }
  public static boolean pair2Sum(ArrayList<Integer> List,int target){
     int bp=-1;
     int n =List.size();
     for (int i = 0; i < List.size(); i++) {
          if(List.get(i) > List.get(i+1)){ // breaking point
            bp=i;
            break;
          }
     }
     int lp=bp+1; // smallest
     int rp=bp; // largest

     while(lp !=rp){
      // case 1
      if(List.get(lp) + List.get(rp) == target){
        return true;
      }
      // case 2
       if(List.get(lp) + List.get(rp) < target){
        lp = (lp+1) % n;
       }else{    // case 3
         rp= (n+rp-1) % n;
       }
      
       
     }
    return false;
  }
  public static void main(String[] args) {
    ArrayList<Integer> sum=new ArrayList<>();
    sum.add(1);
    sum.add(2);
    sum.add(3);
    sum.add(4);
    sum.add(5);
    sum.add(6);
   
    // brute force
   // System.out.println(PairSum1(sum, 51));

   // System.out.println(Pairsum1(sum, 5));

    ArrayList<Integer> List=new ArrayList<>();   
    List.add(10);
    List.add(6);
    List.add(5);
    List.add(8);
      

   // System.out.println(Monotoic(List));
    //System.out.println(Lonely(List));

    // most frequent Number
     ArrayList<Integer> nums=new ArrayList<>();
     nums.add(1);
     nums.add(100);
     nums.add(200);
     nums.add(1);
     nums.add(100);

    // System.out.println(MostFerquentN(nums, 1));

   ArrayList<Integer> list=new ArrayList<>();
    list.add(11);
    list.add(15);
    list.add(6);
    list.add(8);
    list.add(9);
    list.add(10);

    //System.out.println(pair2Sum(list, 50));
         
  }
}