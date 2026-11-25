import java.util.ArrayList;

public class Order{
    private ArrayList<Product> selectedProducts;
    private ArrayList<Integer> selectedQuantities;
    private double total;

    public Order()
    {
        this.selectedProducts = new ArrayList<>(); 
        this.selectedQuantities = new ArrayList<>(); 
        this.total = 0;
    }

    public ArrayList<Product> getSelectedproducts()
    {
        return selectedProducts;
    }

    public ArrayList<Integer> getSelectedquantities()
    {
        return selectedQuantities;
    }

    public double getTotal()
    { 
        return total;
    }

    public void addItem(Product product, int quantity)
    {
       selectedProducts.add(product);
       selectedQuantities.add(quantity);
    }

    public double calculateTotal()
    {
        total = 0;
       for(int i =0; i < selectedProducts.size(); i++)
      {
       Product product = selectedProducts.get(i);
       int quantity = selectedQuantities.get(i);
       double price = product.getPrice();
       double subtotal = quantity * price;
       total += subtotal;
      }
      return total;
    }

    public boolean isEmpty()
    {
        return selectedProducts.isEmpty();

    }

    public void receipt()
    {
      calculateTotal();
      System.out.println("----- T's Bakery Receipt -----");
      System.out.println(" ");
      for(int i =0; i < selectedProducts.size(); i++)
      {
       Product product = selectedProducts.get(i);
       int quantity = selectedQuantities.get(i);
       double price = product.getPrice();
       double subtotal = quantity * price;
       System.out.println(selectedQuantities.get(i) + " x " + product.getName() +  "     " + subtotal);
      }
      
      System.out.println(" ");
      System.out.println("Total: £" + total);
      System.out.println(" ");
      System.out.println("Thank you for your order!");
    }
    }

