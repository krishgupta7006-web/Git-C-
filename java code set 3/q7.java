
class Animal
{
    Animal reproduce()
    {
        IO.println("Animal is reproducing");

        return new Animal();
    }

    
    void eat(String food)
    {
        IO.println("Animal eats: " + food);
    }

    void eat(int quantity)
    {
        IO.println("Animal eats quantity: " + quantity);
    }
}

class Dog extends Animal
{
    @Override
    Dog reproduce()
    {
        IO.println("Dog is reproducing");

        return new Dog();
    }
}

void main()
{
    
    Animal a = new Animal();

    Animal result1 = a.reproduce();

   
    Dog d = new Dog();

    Dog result2 = d.reproduce();

    d.eat("Meat");
    d.eat(5);

    Animal obj = new Dog();

    Animal result3 = obj.reproduce();
}
