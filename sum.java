public class sum {
    public static void main(String[] args) {
        System.out.println(s(8,0));
        
    }
    static int s(int n,int summ)
    {
       if(n<1)
       {
        
        return summ;
       }
        
        return s(n-1,summ+n);
    }
    
}
