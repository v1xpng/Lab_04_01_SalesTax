public class salesTax
{
    public static void main(String[] args)
    {
        double salesTax;
        double salestaxRate = 0.05;
        double purchaseAmount = 9.99;
        double totalPrice;
        
        salesTax = purchaseAmount * salestaxRate;
        totalPrice = purchaseAmount + salesTax;

        System.out.println("Purchase price: " + purchaseAmount);
        System.out.println("Total sales tax: " + salesTax);
        System.out.println("Total price: " + totalPrice);
    }
}