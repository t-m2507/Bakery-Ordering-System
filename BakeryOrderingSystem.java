import java.util.Scanner;
public class BakeryOrderingSystem{
    public static void main(String[] args)
    {
      Scanner scanner = new Scanner(System.in);
      // call different functions 
      // ask if would like to place another order if so return to menu or end program 
      
    }

    private static void WelcomeMessage()
    { 
      
      System.out.println("Welcome to T's bakery");
      System.out.println("Would you like to place an order");
      String response = scanner.nextLine();
      if(response.equals = "yes")
        Menu();
       else 
       System.out.println("Thank you for visiting our bakery");
    }

    private static String Menu()
    {   // display all menu items with price store in an array 
        String menuItems = 
        { "kinder bueno "}
    }
    private static int placeOrder()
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