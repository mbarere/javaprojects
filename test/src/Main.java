class Box
{
    int width;
}

public class Main
{
    public static void main(String [] args)
    {
        Box myBox1 = new Box();
        Box myBox2 = myBox1;

        myBox1.width = 10;
        myBox2.width = 2;

        System.out.println("myBox1.width:" + myBox1.width);
        System.out.println("myBox2.width:" + myBox2.width);

    }
} 