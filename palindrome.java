public class palindrome {
    public static void main(String[] args) {
        String s="madams";
        int start=0;
        int end=s.length()-1;
        boolean b=true;
        while(start<=end)
        {
            if(s.charAt(start)!=s.charAt(end))
            {
                b=false;
                break;
            }
            start++;
            end--;
        }
        System.out.println(b);
    }
    
}
