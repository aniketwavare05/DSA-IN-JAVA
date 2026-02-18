

// public class Array5 {
   // public static void main(String[] args) {
       // Scanner sc=new Scanner(System.in);

        // Array of primitives

       // System.out.print("Enter the number : ");
      // int size = sc.nextInt();

        // int [] arr=new int[5];
        // int i=0;
        // while(i < arr.length){
        //     System.out.print("Enter the number element"+(i+1)+": ");
        //      arr[i] = sc.nextInt();
        //      i++;
        // }

        // **method 1
        //  System.out.println(Arrays.toString(arr));// *Arrays.* is a class having to string method when an given to a string for array 
        
        // **method 2
         // for (int j = 0; j < arr.length; j++) {
        //     System.out.print(arr[j]+" ");
        // }

          // **method 3
        // for (int num : arr) {  // num represent element of the Array
        //     System.out.print(num+" ");
        // }



        // Array of object
        // String [] arr=new String[5];
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print("Enter the element number"+(i+1)+": ");
        //     arr[i]=sc.next();
        // }
        // System.out.println(Arrays.toString(arr));
        
        // modify
        // arr[1]="kunal";
        // System.out.println(Arrays.toString(arr));
        

        //Multidimentional Array
        //int [][] num=new int[3][3];
        
        // int [][] num={  {1,2,3},
        //                 {4,5,6},
        //                 {7,8,9}
        //               };
       
        // for (int i = 0; i < num.length; i++) {
        //     for (int j = 0; j < num[i].length; j++) {
        //       System.out.print(num[i][j]+" ");   
        //     }
        //     System.out.println( );
        // }

        // System.out.print("Enter the number of row: ");
        // int row=sc.nextInt();
        // System.out.print("Enter the number of col: ");
        // int col=sc.nextInt();

        // int [][]arr = new int [row][col];

        // for (int i = 0; i < arr.length; i++) {
        //   for (int j = 0; j < arr[i].length; j++) {
        //     System.out.print("Element at["+ i +"]["+ j +"]: ");
        //     arr[i][j]=sc.nextInt();
        //   }
        // }
        // for (int i = 0; i < row; i++) {
        //   for (int j = 0; j < col; j++) {
        //     System.out.print(arr[i][j]+" ");
              
          // }

          // System.out.println( );
       // }

    //    for (int[]  elem : arr) {
    //        System.out.println(Arrays.toString(elem));
    //    }
    // }
            
//}


// max min Array
// public class Array5{
//   public static void main(String[] args) {
//     int [] arr={12,4,56,645,76};
//     for(int i=0;i<arr.length;i++) {
//       System.out.println(arr[i]+" ");
//     }
   
//     // int max=max(arr);
//     // int min=min(arr);
//     // System.out.println(max+" is the max Array");
//     // System.out.println(min+" is the min Array");
//   }
  
  // public static int min(int[] arr){
  //   int min=Integer.MAX_VALUE;
  //    for(int i =0;i<arr.length;i++){
  //     if(arr[i]<min){
  //       min=arr[i];
  //     }
  //    }
  //    return min;
  // }

  // public static int max(int[] arr){
  //   int max=arr[0];
  //   for (int i = 0; i < arr.length; i++) {
  //     if(arr[i] > max){
  //       max = arr[i];
  //     }
  //   }return max;
  
  //  }

       
       
  // }
  
//Linear Search
// public class Array5{
//   public static void main(String[] args) {
//      int[] arr={ 18,12,9,14,77,50};
//       int target=0;
      //int meth=linearSearch(arr, target);
      // System.out.println(meth);

     
      //}
     
  
  // public static  int linearSearch(int[] arr,int target){
  //   if(arr.length == 0){
  //     return -1;
  //   }

  //   for (int idx = 0; idx < arr.length; idx++) {
  //       int elem = arr[idx];
  //       if(elem == target){
  //         return idx;
  //       }
        
  //   } return -1;// this line will be execute if none of the retrun,hence the target not found
  
  
//   // find character using String

// //}

// import java.util.Arrays;
// import java.util.Scanner;
// public class Array5{
//   public static void main(String[] args) {
//      Scanner sc=new Scanner(System.in);
//      System.out.print("Enter the size: ");
//      int n=sc.nextInt();
     
//      int [] arr=new int[n];
//     System.out.println("Enter the "+n+" Element : ");
//      for (int i = 0; i < arr.length; i++) {
//        //System.out.print(" Enter Element "+(i+1)+"is : ");
//          arr[i]=sc.nextInt();
//      }

//      for(int i=0;i<n;i++){
//       System.out.print(arr[i]+" ");
       
//      } 
//   } 
// }


//
// import java.util.Scanner;
// public class Array5{


//   public static void main(String[] args) {
//    Scanner sc=new Scanner(System.in);
//    System.out.println("Enter the number: ");
//    int size=sc.nextInt();
    
//    int[] arr=new int[size];
//    System.out.println("Enter Element : ");
//    for (int i = 0; i < arr.length; i++) {
// //System.out.println("Enter Element : ");
//      arr[i]=sc.nextInt(); 
//    }
//    System.out.println("Enter x :");
//    int x=sc.nextInt();
//    System.out.println(x +" was found ");

//   } 
//   public static int occ(int [] arr,int x) {
//     int count=0;
//     for (int i = 0; i < arr.length; i++) {
//       if(arr[i] ==  x){
//         count++;
//       }
        
//     }return count;
//   }
// }


// //public class Array5{
//   public static void main(String[] args) {
//      Scanner sc=new Scanner(System.in);
//      System.out.println("Enter the Element size: ");
//      int size=sc.nextInt();

//      int [] arr=new int[size];
//      System.out.print("Enter "+size+" Element: ");
//      for (int i = 0; i < arr.length; i++) {
//          arr[i]=sc.nextInt();
//      }
     
//      boolean sorted=sorted(arr);
//      //System.out.println(sorted);
     
    //  if( sorted == true){
    //   System.out.println("Array is sorted");
    //  }else{
    //   System.out.println("Array is not sorted");
    //  }
    
  //    sorte(arr);
  // }
  // public static void sorte(int [] arr){
  //   Arrays.sort(arr);
  //   System.out.println("Sorted Array is: "+Arrays.toString(arr));
    
  // }
  // public static boolean sorted(int [] arr){
      
  //    for (int i = 1; i < arr.length; i++) {
  //        if(arr[i] < arr[i-1]){
  //           return false;
  //        }
  //    }return true;
  // }
//}


// find max and sub max
// public class Array5{
//   public static void main(String[] args) {
//    int []arr={-2,-5,-3,-5,-1};
//    // int max=max(arr);
//     //System.out.println(max);
//       int smax =secondMax(arr);
//       System.out.println("Second max is :"+smax);
//   }
//   public static int max(int [] arr){
//     int mx=Integer.MIN_VALUE;
//     for(int ele:arr){
//       if( mx < ele){
//          mx = ele;
//       }
//     }return mx;
//   }
//   public static int secondMax(int [] arr){
//    int mx =  max(arr);
//    System.out.println("max number is: "+mx);
//    for (int i = 0; i < arr.length; i++) {
//     if(arr[i] == mx){
//        arr[i] = Integer.MIN_VALUE;
//     }
    

//     }
//     int secondMax=max(arr);
//     return secondMax;
//   }
   
// }


// found the number
// import java.util.Scanner;
// public class Array5{
//   public static void main(String[] args) {
//      Scanner sc=new Scanner(System.in);
//      System.out.print("Enter the element : ");
//      int size=sc.nextInt();
//      int [] arr= new int[size];
//      System.out.print("Enter "+size+" Element in the arrray : ");
//      for (int i = 0; i < arr.length; i++) {
//          arr[i]=sc.nextInt();
//      }
//      int nm=repeateEle(arr);
//      System.out.printf("number found "+nm+" times ");

//   }
//   public static int repeateEle(int []arr){
//     int count =0;
    
//     for (int i = 0; i < arr.length; i++) {
//        for(int j = i+1;j<arr.length;j++){
//             if(arr[i] == arr[j] ){
//               return arr[i];
//             }
//        }
        
//     }return count++;
//   }
// }


// swaping
// public class Array5{
//   public static void main(String[] args) {
//    swap(1,5);
//   }
//   public static void swap(int a,int b){
//     System.out.println("Original value: "+ a +" "+ b);
//     // int temp = a;
//     // a = b;
//     // b = temp;

//     a = a + b ;
//     b= a - b;
//     a =a - b;
    
//     System.out.println("After swaping: "+a+" "+b); 
//   }
// }

// revers
// public class Array5{
  
//   public static void main(String[] args) {
//     reverse();
//   }
//   public static void reverse(){
//     int[] n={1,2,3,4,5,6};
//     for (int i = 0; i < n.length; i++) {
//       System.out.print(n[i]+" ");
        
//     }
//     System.out.println( );
//     int l=n.length;
//     for (int i = 0; i < l / 2; i++) {
//         int temp = n[i];
//         n[i] = n[l-i-1];
//         n[l-i-1]=temp;

//        }   
//        for (int elem : n) {
//        System.out.print(elem+" ");
//     }    
//   }
// }



// linear search

// public class Array5{

//   public static int linearS(int arr[],int key){
//       for (int i = 0; i <arr.length; i++) {
//           if(arr[i] == key){
//             return i;
//           }
//       }
//       return -1;
//   }
//   public static void main(String[] args) {
//      int arr[]={ 2,3,5,6,4,7,8,9,10};
//      int key = 9;

//     int index = linearS(arr, key)  ;
//     if(index == -1){
//       System.out.println("Not Found");
//     }else{
//       System.out.println("key is at index : "+index);
//     }
//   }
// }




// public class Array5{
//    public static int max(int arr[]){
//      int largest=Integer.MIN_VALUE;
//      int smallest=Integer.MAX_VALUE;

//      for (int i = 0; i <arr.length; i++) {
//          if(largest < arr[i]){
//           largest = arr[i];
//          }
//          if(smallest >  arr[i]){
//            smallest = arr[i];
//          }
        
//      } System.out.println("smallest value is : "+smallest);
//      return largest;
//    }
    
//   public static void main(String[] args) {
//       int arr[]={1,2,3,45,8,9};

//       System.out.println("largest value is : "+max(arr));
//   }
// }



// reverse number 
// public class Array5{
//   public static int Reverse(int arr[]){
//      int first =0;
//      int last=arr.length -1;

//      while(first < last){
//         int temp = arr[last];
//         arr[last] = arr[first];
//         arr[first] = temp;
//         first++;
//         last--;
//      } return -1;
//   }

//   public static void main(String[] args) {
//      int arr[]={1,2,4,5,6,7,6,8,9};
//       Reverse(arr);
//       for (int i = 0; i < arr.length; i++) {
//           System.out.print(arr[i]+" ");
//       }
//       System.out.println();
//   }
// }


// 
public class Array5{
  public static void Pair(int arr[]){
    int tp=0;
    for (int i = 0; i < arr.length; i++) {
        int curr=arr[i];
        for (int j = i+1; j < arr.length; j++) {
            System.out.print("("+curr+","+arr[j]+")"); 
           tp++;   
        }
        System.out.println();  
    }
    System.out.println("total Pairs    : "+tp);
  } 
  public static void main(String[] args) {
    int arr[]={2,4,6,8,10};
    Pair(arr);
  }
}