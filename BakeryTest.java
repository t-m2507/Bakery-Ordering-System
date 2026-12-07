public class BakeryTest{

    static int passed = 0;
    static int failed = 0;

    public static void main(String args[])
    {
      testProduct();
      testOrderEmpty();
      testAddItem();
      testCalculateTotal();
      testMultipleItems();

      System.out.println("Tests passed:" + passed);
      System.out.println("Test Failed:" + failed);
    }

    public static void check(String description, boolean condition)
    {
        if(condition)
        {
            passed++;
            System.out.println("PASS: "+ description);
        }

        else
        {
            failed++;
            System.out.println("FAIL: "+ description);
        }
    }

    private static void testProduct()
    {
        Product product = new Product("Test Cookie", 3.50, 20);

        check("Product name", product.getName().equals("Test Cookie"));
        check("Product price", product.getPrice() == 3.50);
        check("Product stock", product.getStock() == 20);
        product.setStock(15);
        check("Stock change", product.getStock() == 15);
    }

    private static void testOrderEmpty()
    {
        Order order = new Order();
        check("New order should be empty", order.isEmpty());
        
    }

    private static void testAddItem()
    {
        Product cookie = new Product("cookie", 3.50,20);
        Order order = new Order();
        order.addItem(cookie,2);

        check("Order contains items", !order.isEmpty());
        check("Correct product stored", order.getSelectedProducts().get(0) == cookie);
        check("Correct quantity stored", order.getSelectedQuantities().get(0) == 2);
    }

   // checks calling calculateTotal twice does not add same items twice
    private static void testCalculateTotal()
    {
        Product testProduct = new Product("bananna bread", 3.50,20);
        Order testOrder = new Order();
        testOrder.addItem(testProduct, 2);
        check("Correct total", testOrder.calculateTotal() == 7.00);
        check("Total does not double", testOrder.calculateTotal() == 7.00);
    }  

    // ensures that different products and quantities can be combined
    // into one order total
    private static void testMultipleItems()
    {
       Product cookie = new Product("cookie", 3.50,20);
       Product brownie = new Product("brownie", 2.50,20); 
       Order testOrder = new Order();
       testOrder.addItem(cookie, 2);
       testOrder.addItem(brownie, 3);

       check("Multiple product total ", testOrder.calculateTotal() == 14.50);
       check("Two products stored", testOrder.getSelectedProducts().size()== 2);
       check("Second quantity correct", testOrder.getSelectedQuantities().get(1) == 3);
    }   
}