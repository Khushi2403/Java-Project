public abstract class OrderImp implements Order{
double price;
	
	public void prepareFood() {
        System.out.println("Preparing your order...");
        System.out.println("Order ready!");
    }

    public void extraCheese() {
    	System.out.println("Extra cheese added! (+20)");
    }

    public void seasoning() {
    	 System.out.println("Seasoning added! (+10)");
    }

   

}