import java.util.ArrayList;
import java.util.Arrays;

public class mergeSort {
    public static void main(String[] args) {
        int[] arr={1,9,1,3,4,0,2,4,5,1};
        //ms(arr,0,arr.length-1);
        //bubbleSort(arr);
       // System.out.println(Arrays.toString(arr));
       char[] arr2=new char[3];
       System.out.println(arr2[1]);

        
    }
    static void ms(int[] arr,int l,int h)
    {
        if(l==h)
        {
            return ;
        }
        int mid=(l+h)/2;
        ms(arr,l,mid);
        ms(arr,mid+1,h);
        merge(arr,l,mid,h);
    }
    static void merge(int[] arr,int l,int m,int h)
    {
        ArrayList<Integer> a=new ArrayList<>();
        int left=l;
        int r=m+1;
        while(left<=m && r<=h)
        {
           if(arr[left]<=arr[r])
           {
            a.add(arr[left]);
            left++;
           } 
           else
           {
            a.add(arr[r]);
            r++;
           }
        }
        while(left<=m)
        {
            a.add(arr[left]);
            left++;
        }
        while(r<=h)
        {
           a.add(arr[r]);
           r++;
        }
        for(int i=l;i<=h;i++)
        {
            arr[i]=a.get(i-l);
        }
        

    }
    static void selection(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int min=i;
            for(int j=i+1;j<arr.length;j++)
            {
               if(arr[j]<arr[min])
               {
                min=j;
               }
            }
        
            //swap
            int t=arr[i];
            arr[i]=arr[min];
            arr[min]=t;
        }
        
    }
    static void bubbleSort(int[] arr)
    {
        for(int i=arr.length-1;i>=0;i--)
        {
            for(int j=0;j<=i-1;j++)
            {
                  if(arr[j]>arr[j+1])
                  {
                    int t=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=t;
                  }
            }
        }
    }

    
}
