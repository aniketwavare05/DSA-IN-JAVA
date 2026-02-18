public  class changeString{
   
    public static void main(String[] args) {
        String str = "abCD";
        StringBuilder sb = new StringBuilder(str);


        String lower = sb.toString().toUpperCase();
        
        sb.setLength(0);
        sb.append(lower);
        System.out.println(sb);

    }
}