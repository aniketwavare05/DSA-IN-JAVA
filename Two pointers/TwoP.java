public class TwoP {

    public static int swap(int[] arr,int a,int b){
      // System.out.println("Original value: "+a +" "+b);
      for(int i=0;i<arr.length;i++){
            int temp = a;
            a = b;
            b = temp;
      }return  
     // System.out.println("After swapping: "+a+" "+b);
    }
   public static void main(String[] args) {
    //    Scanner sc=new Scanner(System.in);
    //    System.out.print("Enter the size: ");
    //    int size=sc.nextInt();

    //    int [] arr=new int[size];
    //    System.out.print("Enter the element: ");
    //    int i=0;
    //    while(i<arr.length){
    //       arr[i]=sc.nextInt();
    //       i++;
    //    }
       swap(arr, 2, 3);
       //System.out.println(swap( 2, 4));
   } 
}
