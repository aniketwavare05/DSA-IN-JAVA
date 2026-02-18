


// public class Array5A {
//     public static void maxSubA(int arr[]){
//         int currSum=0;
//         int maxSum=Integer.MIN_VALUE;

//         for(int i=0;i<arr.length;i++){
//              int start = i;
//              for (int j = i; j <arr.length; j++) {
//                  int end =j;
//                  currSum =0;
//                  for (int k = start; k <= end; k++) {
//                     currSum = currSum + arr[k];
//                  }
//                  System.out.println(currSum);
//                  if(maxSum < currSum){
//                     maxSum = currSum;
//                  }
//              }
//         }
//         System.out.println("max sum : "+maxSum);
//     }
//     public static void main(String[] args) {
//         int arr[]={1,-2,6,-1,3};
//         maxSubA(arr);
//     }
// }



//prefix subArray
// public class Array5A{
//     public static void maxSubA(int arr []){
        
//         int currSum =0;
//         int maxSum = Integer.MIN_VALUE;
//         int prefix[] =new int[arr.length];

//         prefix[0] = arr[0];
//         // calculate prefix array
//         for (int i = 1; i < prefix.length; i++) {
//             prefix[i] = prefix[i-1] + arr[i];
//         }

//         for (int i = 0; i < arr.length; i++) {
//             int start =i;
//             for (int j = i; j < arr.length; j++) {
//                 int end=j;
//                 currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];
                
//                 if(maxSum < currSum){
//                     maxSum = currSum;
//                 }
//             }
//         }
//         System.out.println("max sum = "+maxSum);
//     }
//     public static void main(String[] args) {
//         int arr[]={1,-2,6,-1,3};
//         maxSubA(arr);
//     }
//}


// kadanes Algorithm

// public class Array5A{
//     public static void kadanes(int arr[] ){
//         int ms = Integer.MIN_VALUE;
//         int cs =0;

//         for (int i = 0; i < arr.length; i++) {
//             cs = cs + arr[i];
//             if(cs < 0){
//                 cs = 0;
//             }
//             ms=Math.max(cs,ms);
//         }
//         System.out.println("max SubArray is : "+ms);
//     }
//     public static void main(String[] args) {
//         int arr[]={-2,-3,4,-1,-2,1,5,-3};
//         kadanes(arr);
        
//     }
//}

 
// Duplicate element found

// public class Array5A{
//     public static boolean Duplicate(int arr[]){
        
//         for (int i = 0; i < arr.length -1; i++) {
//             for (int j = i+1; j < arr.length; j++) {
//                 if (arr[i] == arr[j]) {
//                     return true;
//                 }
//             }   
//         } 
//         return false;
//     }
//     public static void main(String[] args) {
//         int arr[]={1,2,3,4,5};
//         System.out.println( Duplicate(arr));
//     }
// }


// Binary search

public class Array5A{
    public static int BinaryS(int arr[],int key){
        int start =0;
        int end = arr.length -1;

        while(start <=end){
            int mid = (start + end) /2;

            //comparisons
            if(arr[mid] == key ){
                return mid;
            }
            if(arr[mid] < key){
                start =mid +1 ;
            }else{
                end = mid -1;
            }
            
        }return -1;
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14};
        int key = 10;
        System.out.println("index for key is: "+BinaryS(arr, key));
    }
}


// bubble search
// import java.util.Arrays;
// public class Array5A{
//     public static int BubbleS(int arr[]){
//         for (int turn = 0; turn < arr.length-1; turn++) {
//             for (int j = 0; j < arr.length-1-turn; j++) {
//                  if(arr[j] > arr[j+1]){
//                     int temp=arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                  }
//             }
           
//         } 
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i]+" ");
//         }
      
//         return -1;
//     }
    
//     public static void SelectionS(int arr[]){
//         for (int i = 0; i < arr.length-1; i++) {
//             int minPos=i;
//             for (int j = i+1; j < arr.length; j++) {
//                 if(arr[minPos] > arr[j]){
//                     minPos = j;
//                 }
//             }
//             //swaping
//             int temp=arr[minPos];
//             arr[minPos]=arr[i];
//             arr[i]=temp;
//         }
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i]+" ");
//         }
//     }

//     public static void InsertionS(int arr[]){
//         for (int i = 1; i < arr.length; i++) {
//             int curr = arr[i];
//             int prev = i-1;
            
//             while(prev >=0 && arr[prev] > arr[curr]){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//             // insertion
//             arr[prev+1] = arr[curr];
//         }
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int arr[]={5,4,1,6,3,2};
//          //BubbleS(arr);
//         // SelectionS(arr);
//         // InsertionS(arr);
        
//         Arrays.sort(arr);
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

 // import java.util.Scanner;
// public class Array5A{    
//     public static void main(String[] args) {                                    
//         Scanner sc=new Scanner(System.in);

//         int arr[][]=new int[3][3];
                                       
//         int num[][]={                                        
//                      {1,2,3},{4,5,6},{7,8,9}                                        
//         };
                                        
//         int key=8;                                        
//         for (int i = 0; i < num.length; i++) {                                        
//             for (int j = 0; j < num.length; j++) {                                        
//                 System.out.print(num[i][j]+" ");
                                                                                            
//             }                                       
//            System.out.println();
                                                                                           
//         }                                       
//         for (int i = 0; i < arr.length; i++) {                                       
//             for (int j = 0; j < arr.length; j++) {                                       
//                 if(num[i][j] == key){                                      
//                     System.out.println("found the cell (" +i+","+j+")");                                      
//                 }                                                                               
//             }
                                    
//         }                                        
//     }                                        
// }




// public class Array5A{
//     // spiral matrix
//     public static void SpiralM(int matrix[][]){
//        int  SR=0;
//        int SC=0;
//        int ER=matrix.length-1;
//        int EC=matrix[0].length-1;

//        while(SR <=ER && SC <=EC){
//         // top
//         for (int j = SC; j <=EC; j++) {
//             System.out.print(matrix[SR][j]+" ");
//         }
//         //Right
//         for (int i = SR+1; i <=ER; i++) {
//             System.out.print(matrix[i][EC]+" ");
//         }
//         // bottom
//         for (int j = EC-1; j >=SC; j--) {
//             if(SC == EC){
//                 break;
//             }
//             System.out.print(matrix[ER][j]+" ");
//         }
//         //left
//         for (int i =ER-1; i>=SR+1; i--) {
//              if(SC == EC){
//                 break;
//             }
//             System.out.print(matrix[i][SC]+" ");
//         }
//         SC++;
//         SR++;
//         EC--;
//         ER--;
//        }
//        System.out.println();
//     }

//     // Diagonal sum

//     public static int DiagonalSum(int matrix[][]){
//         int sum =0;
//         for (int i = 0; i < matrix.length; i++) {
//             // primary Diagonal
//             sum =sum +matrix[i][i];
//             // secondary Diagonal
//             if(i != matrix.length-1-i) 
//             sum =sum +matrix[i][matrix.length-1-i];

//         }
//         return sum;
//     }
//     public static void main(String[] args) {
//       int matrix[][]={ {1,2,3,4},
//                        {5,6,7,8},
//                        {9,10,11,12},
//                        {13,14,15,16},

//       };  
//       //SpiralM(matrix);
//       System.out.println(DiagonalSum(matrix));
//     }
// }


// find the number of 7's that are present in the array



// public class Array5A{
//     public static void FindNo(int arr[][]){
//         int countNo=0;
//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr[0].length; j++) {
//                  if(arr[i][j]== 7){
//                    countNo++;
//                  }
//             }
          
//         }System.out.println("Count the 7's is: "+countNo+" times");
//     }
    
//     public static void countDigit(int arr[]){
//        int  countDigit = 0;
//        int find =2;
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i]==find){
//             countDigit++;
//            }
           
//        }System.out.println("Count the 2's is: "+countDigit+" times");
//     }
    
//     public static void Sum(int arr[][]){
//         // print the sum of 2nd row in the matrix
//         int sum=0;
//         for (int j = 0; j < arr[0].length; j++) {
//             sum = sum +arr[1][j];
//         }
//         System.out.println("sum is: "+sum);
//     }

//     public static void TransposeM(int arr[][]){
//         int row =arr.length;
//         int col =arr[0].length;

//         int transpose[][] =new int [col][row];      
//         for (int i = 0; i < row; i++) {
//             for (int j = 0; j < col; j++) {
//                   transpose[j][i] = arr[i][j];
//                 }
//             }
             
//         for(int i=0;i<col;i++){ 
//            for (int j = 0; j < row; j++) {
//                System.out.print(transpose[i][j]+" ");
//            }
//            System.out.println( );
//         }
//      } 
        

        
        
    
//     public static void main(String[] args) {
//         int arr[][]={ {4,7,8},
//                     {8,5,7},
//                     {1,2,9}};
//         // int arr[]={1,2,3,4,2,7,2};
//         // countDigit(arr);
 
         
//         //  FindNo(arr);
//         //Sum(arr); 
       
//         TransposeM(arr);
//     }
// }