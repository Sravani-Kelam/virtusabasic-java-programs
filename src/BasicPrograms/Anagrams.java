package BasicPrograms;

import java.util.Arrays;
import java.util.Locale;

public class Anagrams {
    public static void main(String args[]){
        String arr1="abc123xyz";
        String brr1="zyx321cba";

       arr1=arr1.toLowerCase();
        brr1=brr1.toLowerCase();
        char[] a=arr1.toCharArray();
        char[] b=brr1.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a,b)){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
