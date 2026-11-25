import java.util.Scanner;
import java.util.ArrayList;
public class BakeryOrderingSystem{
    public static void main(String[] args)
    {
      Product[] products = new Product[8];
       products[0] = new Product("kinderbueno cookies",3.50,20 );
       products[1] = new Product("chocolate chip cookies",2.00,20 );
       products[2] = new Product("biscoff cookies",3.50,20 );
       products[3] = new Product("nutella brownies",2.50,20 );
       products[4] = new Product("biscoff brownies",3.00,20 );
       products[5] = new Product("pistachio brownies",3.50,20 );
       products[6] = new Product("kinder brownies",3.50,20 );
       products[7] = new Product("cinnamonbuns",3.00,20 );

       
      Scanner scanner = new Scanner(System.in);
      // call different functions 
      // ask if would like to place another order if so return to menu or end program 
       WelcomeMessage(scanner, products);
       scanner.close();
       
    }

    private static void WelcomeMessage(Scanner scanner, Product[] products)
    { 
      
      System.out.println("Welcome to T's bakery");
    
        System.out.println("Would you like to place an order?");
        String response = scanner.nextLine();
        while(!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            response = scanner.nextLine();
          }

       if(response.equalsIgnoreCase("yes"))
      {
        System.out.println("Here's the menu");
        Menu(scanner, products);
      }
         else
      {
       System.out.println("Thank you for visiting our bakery.");
      }
    }

    private static void Menu(Scanner scanner, Product[] products)
    {   // display all menu items with price store in an array 
      
      int index = 0;
       for(int i=0; i < products.length; i++)
        {
          index = i + 1;

          System.out.println( index +". "+ products[i].getName() +" £" + products[i].getPrice() );
        }

        placeOrder(scanner,products);
        

    }
      private static void placeOrder(Scanner scanner, Product[] products)
    {
        // ask what they would like to order
        // calculate total cost    
        ArrayList<Integer> selectedProducts = new ArrayList<>() ;
        ArrayList<Integer> selectedQuantities = new ArrayList<>();
        double total = 0;
        String response;
        int index;

        do {
        System.out.println("What would you like to order? Enter the item number.");
         while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
        }
        int choice = scanner.nextInt();
        while(choice < 1 || choice > 8 )
        {
          System.out.println("Invalid item number.Enter a number between 1 and 8");
          while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer between 1 and 8");
          scanner.next();
        }
          choice = scanner.nextInt();
        }

        

        index = choice -1;
        System.out.println("How much would you like?");
         while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
        }
        int quantity = scanner.nextInt();
        while(quantity <= 0 )
        { 
         System.out.println("Please enter a number bigger then 0.");
        
         quantity = scanner.nextInt();
        }
        scanner.nextLine();

        boolean stockAvailable = stock(products,quantity,index);
        int currentStock = products[index].getStock() ;
        if(stockAvailable == true)
        {
          selectedProducts.add(choice);
          selectedQuantities.add(quantity);
          double productCost = products[index].getPrice()  ;
          double subtotal = productCost * quantity ;
          total += subtotal;
        
        }
        else if(currentStock == 0)
        {
          System.out.println("Sorry this item is sold out");
        }

        else
        {
          System.out.println("Sorry there are only " +currentStock +" available");
          System.out.println("Would you like " + currentStock + " instead?");
          String answer= scanner.nextLine();
          while(!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            answer = scanner.nextLine();
          }
          if(answer.equalsIgnoreCase("yes"))
          {
           quantity = currentStock;
           stockAvailable = stock(products,quantity,index);
           selectedProducts.add(choice);
           selectedQuantities.add(quantity);
           double productCost = products[index].getPrice() ;
           double subtotal = productCost * quantity ;
           total += subtotal;
          }
        }

          System.out.println("Would you like to order anything else?");
          response = scanner.nextLine();
          while(!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            response = scanner.nextLine();
          }
        
     } while(response.equalsIgnoreCase("yes"));

     if(selectedProducts.isEmpty())
    {
      System.out.println("Thank you for visting our bakery. Hope to see you next time.");
    }

    else
    {
    receipt(products,selectedProducts,selectedQuantities,total);
    }
    
    } 

    private static boolean stock(Product[] products, int quantity, int index)
    {
      int currentStock = products[index].getStock();
      if(quantity <= currentStock)
      { 
        int newStock = currentStock - quantity;
        products[index].setStock(newStock);
        return true;
      }
      else
      {
        return false;
      }
    // once order has been placed minus quantities from stock
    }
     
    private static void receipt(Product[] products,
    ArrayList<Integer> selectedProducts, ArrayList<Integer> selectedQuantities,double total )
    {
    // display receipt with total 
    
      int index;
      System.out.println("----- T's Bakery Receipt -----");
      System.out.println(" ");
      for(int i =0; i < selectedProducts.size(); i++)
      {
       index = selectedProducts.get(i) - 1;
       int quantity = selectedQuantities.get(i);
       double price = products[index].getPrice();
       double subtotal = quantity * price;
       System.out.println(selectedQuantities.get(i) + " x " + products[index].getName() +  "     " + subtotal);
      }
      
      System.out.println(" ");
      System.out.println("Total: £" + total);
      System.out.println(" ");
      System.out.println("Thank you for your order!");
    }

    
  }
    
    

