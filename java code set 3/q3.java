
class Vehicle
{
    int rentPerDay = 1000;

    int calculateRent(int days)
    {
        return rentPerDay * days;
    }
}

class Car extends Vehicle
{
    @Override
    int calculateRent(int days)
    {
        int rent = super.calculateRent(days);

        return rent + 500;
    }
}

class LuxuryCar extends Car
{
    @Override
    int calculateRent(int days)
    {
        int rent = super.calculateRent(days);

        return rent + 2000;
    }
}

void main()
{
    Vehicle v = new Vehicle();
    Car c = new Car();
    LuxuryCar l = new LuxuryCar();

    Vehicle vehicles[] = {v, c, l};

    int days = 5;

    for(int i = 0; i < vehicles.length; i++)
    {
        IO.println("Rent: " + vehicles[i].calculateRent(days));
    }
}
