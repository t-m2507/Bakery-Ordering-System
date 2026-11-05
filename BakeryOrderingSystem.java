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

       if(response.equalsIgnoreCase("yes"))
      {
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

        for(int i=0; i < products.length; i++)
          System.out.println(products[i] +" £" + prices[i]);
        

    }
    private static void placeOrder(Scanner scanner)
    {
        // ask what they would like to order 
        // calculate total cost 
        // display receipt with total 
    }
    private static void stock()
    {
       // once order has been placed minus quantities from stock 
    }
    
}