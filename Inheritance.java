class supercl
{
    int a=10;
}

class im extends supercl
{

}
    class subcl extends im
{   

    public static void main(String[] args)
    {
        subcl obj=new subcl();
        System.out.println(obj.a);
    }
}