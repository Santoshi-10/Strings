import java.util.Arrays;
import java.util.Scanner;
public class Anagrams {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        char[] str1=s1.toCharArray();
        char[] str2=s2.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        if(str1.length!=str2.length)
        {
           System.out.println(false);
        }
        else
        {
               for(int i=0;i<str1.length;i++)
               {
                if(str1[i]!=str2[i])
                {
                    System.out.println(false);
                }
               }
               System.out.println(true);
        }


        
    }
    
}
