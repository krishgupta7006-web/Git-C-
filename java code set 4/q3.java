
interface Drawable
{
    void draw();
}


abstract class Shape
{
    abstract double calculateArea();

    void display()
    {
        IO.println("Displaying Shape");
    }
}

class Circle extends Shape implements Drawable
{
    double radius;

    Circle(double radius)
    {
        this.radius = radius;
    }

    @Override
    double calculateArea()
    {
        return 3.14 * radius * radius;
    }

    @Override
    public void draw()
    {
        IO.println("Drawing Circle");
    }
}


class Rectangle extends Shape implements Drawable
{
    double length;
    double width;

    Rectangle(double length, double width)
    {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea()
    {
        return length * width;
    }

    @Override
    public void draw()
    {
        IO.println("Drawing Rectangle");
    }
}


void main()
{
    Circle c = new Circle(5);


    c.display();
    c.draw();

    IO.println("Radius: " + c.radius);
    IO.println("Area of Circle: " + c.calculateArea());

    Rectangle r = new Rectangle(10, 5);


    r.display();
    r.draw();

    IO.println("Length: " + r.length);
    IO.println("Width: " + r.width);
    IO.println("Area of Rectangle: " + r.calculateArea());
}
