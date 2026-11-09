import java.util.Scanner;
import java.util.ArrayList;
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

        placeOrder(scanner, products, prices);
        

    }

    private static void placeOrder(Scanner scanner, String[] products, double[] prices)
    {
        // ask what they would like to order
        ArrayList<Integer> selectedProducts = new ArrayList<>() ;
        ArrayList<Integer> selectedQuantities = new ArrayList<>();
        double total = 0;
        String response;

        do {
        System.out.println("What would you like to order? Enter the product number.");
        int choice = scanner.nextInt();
        selectedProducts.add(choice);
        int index = choice -1;

        System.out.println("How much would you like?");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        selectedQuantities.add(quantity);
        
       double productCost = prices[index] ;

      double subtotal = productCost * quantity ;

      total += subtotal;
      System.out.println("Would you like to order anything else?");
      response = scanner.nextLine();
     } while(response.equalsIgnoreCase("yes"));
      



         
        // calculate total cost 
        // display receipt with total 
    }
    private static void stock()
    {
       // once order has been placed minus quantities from stock 
    }
    
}