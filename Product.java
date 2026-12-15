// Product class is a blueprint for each product in the bakery 
// Each instance stores it's own 3 attributes name, price and stock
public class Product {
    // private attributes used to demonstrate encapsulation 
    // restricts direct access to the data throughout the program
    private String name;
    private double price;
    private int stock;

    // constructor method initialises each Product 
    // with it's own name, price and initial stock level 
    // parameters allow different values to be assigned 
    // when new instances are created
    public Product(String name, double price, int stock)
    {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getter method allow other classes , parts of the program to return the value for each attribute 
    // without directly accessing the private variable
    public String getName()
    {
        return name;
    }

    public double getPrice()
    {
        return price;
    }

    public int getStock()
    {
        return stock;
    }

    // setter method allows stock levels to be updated 
    // when a customer successfully places an order 
    // without accessing private variable 
    public void setStock(int newStock)
    { 
        this.stock = newStock;
        
    }

}
