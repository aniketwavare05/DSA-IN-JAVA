public class subStrOfstr {
    public static void main(String[] args) {
        // String s= "JaiShankar";
        // System.out.println(s.substring(3));
        // System.out.println();


        String str ="Avi";
        for (int i = 0; i < str.length(); i++) {
            for (int j=i; j<str.length(); j++) {
              System.out.print(str.substring(i,j+1)+" ");
            }     
            System.out.println();
        }
       
    }
}
