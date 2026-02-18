public class removeconsecutiveChar{

    public static String removeConsecutive(String str){
        if(str.length() <= 1){
            return str;
        }
        StringBuilder  result =new StringBuilder();

        result.append(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            if(str.charAt(i) != str.charAt(i-1)){
                result.append(str.charAt(i));
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "aaabbccdaa";
        System.out.println(removeConsecutive(str));
    }
}