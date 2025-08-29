public class rec {
    public static void main(String[] args) {
        num(0);
        
    }
    static int c=0;
    static void num(int n)
    {
       
        if(n==4)
        {
            return ;
        }
        c++;
        System.out.println(c);
        num(n+1);
    }
    
}
