import java.util.ArrayList;
import java.util.Scanner;
public class BakeryOrderingSystem{
    public static void main(String[] args)
    {
      Scanner scanner = new Scanner(System.in);
      // call different functions 
      // ask if would like to place another order if so return to menu or end program 
       WelcomeMessage(scanner);
       scanner.close();
      
    }

    private static void WelcomeMessage(Scanner scanner)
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
        Menu(scanner);
      }
         else
      {
       System.out.println("Thank you for visiting our bakery.");
      }
    }

    private static void Menu(Scanner scanner)
    {   // display all menu items with price store in an array 
      
      String[] products = 
        { "kinderbueno cookies", "chocolate chip cookies", 
        "biscoff cookies","nutella brownies","biscoff brownies",
        "pistachio brownies","kinder brownies", "cinnamonbuns" };
        double[] prices = 
        {3.50,2.00,
        3.50,2.50,3.00,
        3.50,3.50,3.00};
        int[] stock = new int[8];
        for(int i=0; i < stock.length; i++)
        { 
          stock[i] = 20;
        }
        
        int index = 0;
        String item = "";
        double cost = 0;

        for(int i=0; i < products.length; i++)
        {
          index = i + 1;
          item = products[i];
          cost = prices[i];

          System.out.println( index +". "+ item +" £" + cost );
        }

        placeOrder(scanner, products, prices, stock);
        

    }
      private static void placeOrder(Scanner scanner, String[] products, double[] prices,int[] stock)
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

        boolean stockAvailable = stock(index,quantity,stock);
        if(stockAvailable == true)
        {
          selectedProducts.add(choice);
          selectedQuantities.add(quantity);
          double productCost = prices[index] ;
          double subtotal = productCost * quantity ;
          total += subtotal;
        
        }
        else if(stock[index] == 0)
        {
          System.out.println("Sorry this item is sold out");
        }

        else
        {
          System.out.println("Sorry there are only " + stock[index]+" available");
          System.out.println("Would you like " + stock[index] + " instead?");
          String answer= scanner.nextLine();
          while(!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            answer = scanner.nextLine();
          }
          if(answer.equalsIgnoreCase("yes"))
          {
           quantity = stock[index];
           stockAvailable = stock(index,quantity,stock);
           selectedProducts.add(choice);
           selectedQuantities.add(quantity);
           double productCost = prices[index] ;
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

     receipt(products,prices,selectedProducts,selectedQuantities,total);

    } 

    private static boolean stock(int index,int quantity,int[] stock)
    {
      if(quantity <= stock[index])
      { 
        stock[index] = stock[index] - quantity ;
        return true;
      }
      else
      {
        return false;
      }
    // once order has been placed minus quantities from stock
    }
     
    private static void receipt(String[] products, double[] prices,
    ArrayList<Integer> selectedProducts, ArrayList<Integer> selectedQuantities,double total )
     // display receipt with total 
    {
      int index;
      System.out.println("----- T's Bakery Receipt -----");
      System.out.println(" ");
      for(int i =0; i < selectedProducts.size(); i++)
      {
       index = selectedProducts.get(i) - 1;
       int quantity = selectedQuantities.get(i);
       double price = prices[index];
       double subtotal = quantity * price;
       System.out.println(selectedQuantities.get(i) + " x " + products[index] +  "     " + subtotal
      );
      }
      System.out.println(" ");
      System.out.println("Total: £" + total);
      System.out.println(" ");
      System.out.println("Thank you for your order!");

    }
  }
    
    
