import java.util.Scanner;
public class BakeryOrderingSystem{
    public static void main(String[] args)
    { 
      // Array of Product objects created to store all bakery products that are available
      Product[] products = new Product[8];
      // Each element in the array holds an instance of a different product with it's specific attributes
       products[0] = new Product("kinderbueno cookies",3.50,20 );
       products[1] = new Product("chocolate chip cookies",2.00,20 );
       products[2] = new Product("biscoff cookies",3.50,20 );
       products[3] = new Product("nutella brownies",2.50,20 );
       products[4] = new Product("biscoff brownies",3.00,20 );
       products[5] = new Product("pistachio brownies",3.50,20 );
       products[6] = new Product("kinder brownies",3.50,20 );
       products[7] = new Product("cinnamon buns",3.00,20 );

      Scanner scanner = new Scanner(System.in);
      String response; 
      // do while loop allows program to serve multiple customers without restarting the program
      do{
      welcomeMessage(scanner, products);
      System.out.println("Would you like to serve another customer?");
      response = scanner.nextLine();
      // input validation ensures only yes or no answers are accepted
      while(!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            response = scanner.nextLine();
          }
        } while(response.equalsIgnoreCase("yes"));
       // bakery ordering process will restart only when another customer is to be served

      System.out.println("Thank you for using T's Bakery Ordering System.Have a great day!");
      scanner.close();
       
    }

    private static void welcomeMessage(Scanner scanner, Product[] products)
    { 
      // Method acts as entry point to the Bakery Ordering System
      // Welcome message displayed and determines user's intentions
      System.out.println("Welcome to T's bakery");
    
        System.out.println("Would you like to place an order?");
        String response = scanner.nextLine();
        // String variable stores user inputs so these can be evaluated and determine where the user is redirected
        // input validation implemented via while loop to ensure unexpected responses do not disrupt program flow
        while(!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            response = scanner.nextLine();
          }
      // if-else condition used to determine next stage of execution
       if(response.equalsIgnoreCase("yes"))
      // if customer enters yes menu method called to display menu 
      {
        System.out.println("Here's the menu");
        menu(scanner, products);
      }
         else
      // if customer enters no exit message displayed
      {
       System.out.println("Thank you for visiting T's bakery.");
      }
    }

    private static void menu(Scanner scanner, Product[] products)
    {   // displays all menu items with their prices
      
      int index = 0;
      // for loop iterates through products array to output each item on the menu in the correct format 
       for(int i=0; i < products.length; i++)
        {
          // index variable increments i by one to give each product an item number that begins with 1
          // as array indexing starts at 0
          index = i + 1;

          System.out.println( index +". "+ products[i].getName() +" £" + products[i].getPrice() );
          // Getter methods used to retrieve each products name and price 
          // attributes are encapsulated and can only be accessed via the class's public methods 
        }
        // program flow once menu is displayed, placeOrder method is called
        placeOrder(scanner,products);
        

    }
      private static void placeOrder(Scanner scanner, Product[] products)
    {
        // a new order object is instantiated for each customer 
        // allows all selected products and corresponding quantities to be stored together in the same object
        // ensures orders for each customer can be handled separately

        Order order = new Order();
        String response;
        int index;

       // do while loop implemented so order process can repeat for multiple items
        do {
        System.out.println("What would you like to order? Enter the item number.");
        
        // series of while loops used to implement input validation and reject invalid inputs
        // the hasNextInt() method checks whether or not input is an integer before input is retrieved   
        // Prevents an InputMismatchException when non-numeric input is entered 
        
        while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
          // next() method consumes invalid input so validation loop can request another input
        }
        int choice = scanner.nextInt();
        // second validation check ensures selceted item number is within the range item numbers present in the menu
        while(choice < 1 ||choice > products.length)
        {
          System.out.println("Invalid item number.Enter a number between 1 and 8");
          while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer between 1 and 8");
          scanner.next();
        }
          choice = scanner.nextInt();
        }

        
        // item number is converted into array index
        // since array indexes start at 0
        index = choice -1;
        System.out.println("How much would you like?");
        
        // input validation ensure that quantity is an integer 
        // prevents invalid inputs from being processed
         while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
        }
        int quantity = scanner.nextInt();
        // while loop ensure that the user enters quantity greater than 0
        // prevents user from entering 0 or negative quantities
        while(quantity <= 0 )
        { 
         System.out.println("Please enter a number bigger than 0.");
         while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
        }
        
         quantity = scanner.nextInt();
        }
        scanner.nextLine();

        // stock call to check if requested quantity is available
        boolean stockAvailable = stock(products,quantity,index);
        int currentStock = products[index].getStock() ;
        // getter method used to access private stock attribute which will help determine next response
       

        if(stockAvailable == true)
        // if stock is sufficient selected Product and requested quantity will be passed to Order object
        // through the addItem() method
        {
          order.addItem(products[index], quantity);
        }

        else if(currentStock == 0)
        // if no stock available sold out message displayed
        {
          System.out.println("Sorry this item is sold out");
        }

        else
        // if requested amount exceeds available stock 
        // user is given option to change to a different quantity 
        // also informed of the remaining quantity 
        {
          System.out.println("Sorry there are only " +currentStock +" available");
          System.out.println("Would you like to order a different quantity instead?");
          String answer= scanner.nextLine();
          // response validated to ensure only yes or no is entered 
          // prevents code from crashing if invalid input is entered
          while(!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            answer = scanner.nextLine();
          }
          if(answer.equalsIgnoreCase("yes"))
        {
          // if user would like to change quantity asked for a new quantity 
          // new quantity checked against stock  
           System.out.println("How much would you like instead?");
          while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
        }
        
        quantity = scanner.nextInt();

          while(quantity <= 0 )
        { 
         System.out.println("Please enter a number bigger then 0.");
          while (!scanner.hasNextInt()) 
        {
          System.out.println("Please enter an integer");
          scanner.next();
        }
       
        quantity = scanner.nextInt();
        
      }


        stockAvailable = stock(products,quantity,index);
        if(stockAvailable)
          {
           order.addItem(products[index], quantity);
          }
          else 
          {
            System.out.println("Sorry there is insufficient stock");
          }
          scanner.nextLine();
          }
        }
          
         // customer is given the choice to order multiple items
          System.out.println("Would you like to order anything else?");
          response = scanner.nextLine();
          // input validation ensures only yes or no answers are taken
          while(!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no"))
          { 
            System.out.println("Please enter yes or no");
            response = scanner.nextLine();
          }
        
     } while(response.equalsIgnoreCase("yes"));
    // do while repeats until customer would like to keep ordering 
    
     if(order.isEmpty())
    // order object is checked to see if there are no selected products
    // ensures empty receipts are not printed

    {
      System.out.println("Thank you for visiting T's bakery. Hope to see you soon.");
    }
    
    else
    // if not empty receipt method called 
    // order summary and total calculated and printed
    {
     order.receipt();
    }
    
    } 

    private static boolean stock(Product[] products, int quantity, int index)
    {
      int currentStock = products[index].getStock();
      
      // if statement is used to check quantity requested is available
      
      if(quantity <= currentStock)
      {// if item is available new stock levels are calculated
       // and updated via the products setter method
        
        int newStock = currentStock - quantity;
        products[index].setStock(newStock);
        return true;
        // indicates stock was sufficient 
      }
      else
      // stock levels are insufficient and will not be modified 
      {
        return false;
      }
    
    } 
  }

    
    

