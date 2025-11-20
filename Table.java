class Table{
    static int sum(int n)
    {
        if(n==0) return 1;
        return sum(n-1)+n;

    }
    public static void main(String[] args) {
        System.out.println(sum(10));
    }
}