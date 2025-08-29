import java.util.ArrayList;
import java.util.Arrays;
public class Sort {
    public static void main(String[] args) {
        String s="hello";
        ArrayList<Character> ch=new ArrayList<>();
        for(char c:s.toCharArray())
        {
            ch.add(c);
        }
        // char[] ch=s.toCharArray();
        // Arrays.sort(ch);
        // String r="";
        // for(char i:ch)
        // {
        //     r+=i;
        // }
        // System.out.println(r);
        for(int i=0;i<ch.size();i++)
        {
            for(int j=0;j<ch.size();j++)
            {
                if(ch.get(i)>ch.get(j))
                {
                    char t=ch.get(i);
                    ch.set(i,ch.get(j));
                     ch.set(j,t);
                    
                }
            }
        }
        System.out.println(ch);
        String r="";
        for(char i: ch)
        {
           r+=i;
        }
        System.out.println(r);
        
    }
    int[] arr={1,2,3,3,3,3,3,3,7};
    for(int i: arr)
    {
        if(arr.)
    }
    
}
