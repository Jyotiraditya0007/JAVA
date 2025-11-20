
class Array1
{
    public static void main(String[] args) 
    {

        int arr[]={1,2,3,3,2,2,3,1};

        for(int i=0; i<arr.length-1; ++i)
        {
            boolean dup=false;
            for(int j=i+1; j<arr.length;++j)
        
        {
        if(arr[i]==arr[j] && arr[i]!=-1)
            {
                arr[j]=-1;
                dup=true;
            }
        }
        if(dup )
        {
            System.out.println(arr[i]);

        }
     
    }    
}
}       

