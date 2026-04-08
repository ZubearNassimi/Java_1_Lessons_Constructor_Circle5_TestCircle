package Lessons.Constructor.Circle5;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle myCircle = new Circle(10);
        Circle yourCircle = new Circle(10);

        boolean b = myCircle.equals(yourCircle);
        System.out.println(b);
    }
}
