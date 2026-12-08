
abstract class Shape
{
    abstract double area();

    abstract double perimeter();

    boolean compareArea(Shape s)
    {
        return this.area() > s.area();
    }

    
    boolean compareArea(double value)
    {
        return this.area() > value;
    }
}

class Circle extends Shape
{
    double radius;

    Circle(double radius)
    {
        this.radius = radius;
    }

    
    Circle()
    {
        this(1);
    }

    @Override
    double area()
    {
        return 3.14 * radius * radius;
    }

    @Override
    double perimeter()
    {
        return 2 * 3.14 * radius;
    }
}

class Rectangle extends Shape
{
    double length;
    double breadth;

    Rectangle(double length, double breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }

   
    Rectangle(double side)
    {
        this(side, side);
    }

    @Override
    double area()
    {
        return length * breadth;
    }

    @Override
    double perimeter()
    {
        return 2 * (length + breadth);
    }
}

class Triangle extends Shape
{
    double a, b, c;


    Triangle(double a, double b, double c)
    {
        this.a = a;
        this.b = b;
        this.c = c;
    }

   
    Triangle(double side)
    {
        this(side, side, side);
    }

    @Override
    double area()
    {
        double s = (a + b + c) / 2;

        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }

    @Override
    double perimeter()
    {
        return a + b + c;
    }
}

void main()
{
    Circle c = new Circle(5);

    Rectangle r = new Rectangle(10, 6);

    Triangle t = new Triangle(3, 4, 5);

    IO.println("Circle larger than Rectangle: "
               + c.compareArea(r));

    IO.println("Rectangle larger than area 40: "
               + r.compareArea(40));


    Shape shapes[] = {c, r, t};

    for(int i = 0; i < shapes.length; i++)
    {
        for(int j = i + 1; j < shapes.length; j++)
        {
            if(shapes[i].area() < shapes[j].area())
            {
                Shape temp = shapes[i];

                shapes[i] = shapes[j];

                shapes[j] = temp;
            }
        }
    }

   

    for(int i = 0; i < shapes.length; i++)
    {
        IO.println("\nShape: " + shapes[i].getClass().getSimpleName());

        IO.println("Area: " + shapes[i].area());

        IO.println("Perimeter: " + shapes[i].perimeter());
    }
}
