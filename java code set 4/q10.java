
class InvalidAgeException extends Exception
{
    InvalidAgeException(String message)
    {
        super(message);
    }
}

class Student
{
    String name;
    int age;

    Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    void checkEligibility() throws InvalidAgeException
    {
        if(age < 18)
        {
            throw new InvalidAgeException("Student is not eligible. Age must be 18 or above.");
        }
        else
        {
            IO.println("Student is Eligible");
        }
    }
}

void main()
{
    Student s = new Student("Krish", 17);

    try
    {
        s.checkEligibility();
    }
    catch(InvalidAgeException e)
    {
        IO.println("Exception: " + e.getMessage());
    }
}