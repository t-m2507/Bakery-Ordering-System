import java.util.ArrayList;
// order class is responsible for managing an individual customers order
// stores three attributes the items the customer has chosen to order, their quantities
// the total cost of the order 


public class Order{
    // used two dynamic array lists to store selected items and corresponding quantities 
    // used ArrayLists as unlike arrays they don't have a fixed size 
    // they can expand as the customer adds more items to their order
    private ArrayList<Product> selectedProducts;
    private ArrayList<Integer> selectedQuantities;
    // stores calculated total of customers order
    private double total;

    // constructor method initialises an order object whenever a customer begins an order 
    // Both ArrayLists are initially empty
    // total is initialised to 0
    public Order()
    {
        this.selectedProducts = new ArrayList<>(); 
        this.selectedQuantities = new ArrayList<>(); 
        this.total = 0;
    }
    
    // Getter method provide access to selected products 
    // This allows other classes to retrieve the customer's selected products
    public ArrayList<Product> getSelectedProducts()
    {
        return selectedProducts;
    }
   
    // Getter method to access quantities associated with customer's selected products 
    public ArrayList<Integer> getSelectedQuantities()
    {
        return selectedQuantities;
    }

    // Method adds the customers selected product and quantities to their respective ArrayLists
    // Both values are stored in corresponding indexes 
    // Allows the program to associate each selected product to it's corresponding quantity
    public void addItem(Product product, int quantity)
    {
       selectedProducts.add(product);
       selectedQuantities.add(quantity);
    }

    // calculates total for customer's order
    // loop through the selcted products and calculates a subtotal for each  
    public double calculateTotal()
    {
        // sets initial value of total to 0 at the start of the function
        // if method is called multiple times total varibale is reset 
        // previously caculated value will not be added to a new customer's order
        total = 0;
       for(int i =0; i < selectedProducts.size(); i++)
      {
       // implemented the get() method to access specific elements in ArrayList
       // using the same index corresponding product and quantity are retrieved 
       Product product = selectedProducts.get(i);
       int quantity = selectedQuantities.get(i);
       // getter method used to retrieve individual item prices
       double price = product.getPrice();
       // subtotal calculated by multiplying quantity and item price 
       // value of each subtotal is added to the running total
       double subtotal = quantity * price;
       total += subtotal;
      }

      // returns final calculated total when method is called
      return total;
    }

    // method checks if ArrayList of selectedProducts is empty 
    // if empty returns true 
    // else returns false
    // method helps avoid printing unnecesarry receipts 
    public boolean isEmpty()
    {
        return selectedProducts.isEmpty();

    }

    // generates the customer's receipt 
    // displays each selected item,requested quantity for each and subtotal
    public void receipt()
    {
      // calls calculateTotal() to ensure total is calculated 
      // so it can be displayed in the receipt
      calculateTotal();
      System.out.println("----- T's Bakery Receipt -----");
      System.out.println(" ");

      // iterates through the selcted products 
      // to display each item with corresponding quantity and subtotal
      for(int i =0; i < selectedProducts.size(); i++)
      {
       Product product = selectedProducts.get(i);
       int quantity = selectedQuantities.get(i);
       double price = product.getPrice();
       double subtotal = quantity * price;
       System.out.println(selectedQuantities.get(i) + " X " + product.getName() +  "     " + subtotal);
      }
      // displays final calculated total
      // along with a closing message
      System.out.println(" ");
      System.out.println("Total: £" + total);
      System.out.println(" ");
      System.out.println("Thank you for your order!");
    }
    }

