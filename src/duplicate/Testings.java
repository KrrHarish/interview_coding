//import java.util.Arrays;
//
//public class Testings
//{
//    public static void main(String[] args){
//
//        String str1 = "listen";
//        String str2 = "silent";
//
//        if(areAnagram(str1, str2)){
//            System.out.println("are anagrams");
//        }
//        else{
//            System.out.println("are not anagrams");
//        }
//    }
//
//    public static boolean areAnagram(String Str1, String Str2){
//
//        Str1 = Str1.replaceAll("\\s", "").toLowerCase();
//        Str1 = Str2.replaceAll("\\s", "").toLowerCase();
//
//        if(Str1.length()!=Str2.length()){
//            return false;
//        }
//
//        char[] charArray1 = Str1.toCharArray();
//        char[] charArray2 = Str1.toCharArray();
//
//        sortByArayys(charArray1);
//        sortByArayys(charArray2);
//
//        return Arrays.equals(charArray1, charArray2);
//
//    }
//}