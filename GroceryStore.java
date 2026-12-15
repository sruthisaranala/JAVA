public class GroceryStore{
	public static void main(String[] args){
	 double price = 1144.58;
         int quantity = 5;
         double totalBill = price * quantity;
         int roundedBill =(int) totalBill;
	 System.out.println("Price:"+price);
	 System.out.println("Quantity:"+quantity);
	 System.out.println("totalBill:"+totalBill);
	 System.out.println("RoundedBill:"+roundedBill);
	}
}

