

interface Payment
{
    void makePayment(double amount);

    void generateReceipt();
}

class CreditCardPayment implements Payment
{
    @Override
    public void makePayment(double amount)
    {
        IO.println("Payment through Credit Card");
        IO.println("Amount Paid: Rs. " + amount);
    }

    @Override
    public void generateReceipt()
    {
        IO.println("Credit Card Receipt Generated");
    }
}


class UPIPayment implements Payment
{
    @Override
    public void makePayment(double amount)
    {
        IO.println("Payment through UPI");
        IO.println("Amount Paid: Rs. " + amount);
    }

    @Override
    public void generateReceipt()
    {
        IO.println("UPI Receipt Generated");
    }
}


class CashPayment implements Payment
{
    @Override
    public void makePayment(double amount)
    {
        IO.println("Payment through Cash");
        IO.println("Amount Paid: Rs. " + amount);
    }

    @Override
    public void generateReceipt()
    {
        IO.println("Cash Receipt Generated");
    }
}


void main()
{
    Payment p;

    
    p = new CreditCardPayment();

    
    p.makePayment(5000);
    p.generateReceipt();
    p = new UPIPayment();

  
    p.makePayment(2000);
    p.generateReceipt();

    p = new CashPayment();

    p.makePayment(1000);
    p.generateReceipt();
}
