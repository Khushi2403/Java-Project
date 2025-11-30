import java.util.Scanner;

public class OrderDriver {
	
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int totalBill = 0;
        int choice;

        while (true) {

            System.out.println("\n------ MENU ------");
            System.out.println("1. Pizza - 120");
            System.out.println("2. Burger - 80");
            System.out.println("3. Vadapav - 25");
            System.out.println("4. Biryani - 150");
            System.out.println("5. Show Total Bill");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            Order item = null;

            if (choice == 1)
            {
            	item = new Pizza();
            	
            }
            else if (choice == 2)
            {
            	item = new Burger();
            }
            else if (choice == 3)
            {
            	item = new Vadapav();
            }
            else if (choice == 4)
            {
            	item = new Biryani();
            }
            else if (choice == 5) 
            {
                System.out.println("Your Total Bill = Rs. " + totalBill);
                continue;
            }
            else if (choice == 6)
            {
                break;
            }
            else 
            {
                System.out.println("Invalid choice!");
                continue;
            }

          
            item.prepareFood();

         

        
            System.out.print("Add extra cheese? (y/n): ");
            char c = sc.next().charAt(0);
            if (c == 'y' || c == 'Y') 
            {
                item.extraCheese();
                totalBill+=20;
                
            }
            
            else
            {
            	System.out.println("Invalid input");
            	
            	
            }

           
            System.out.print("Add seasoning? (y/n): ");
            char s = sc.next().charAt(0);
            if (s == 'y' || s == 'Y') {
                item.seasoning();
                totalBill+=10;
               
            }
            
            else
            {
            	System.out.println("Invalid input");
            	
            	
            }

            totalBill += item.getPrice();

           
        }

        System.out.println("\nThank you! Final Bill = Rs. " + totalBill);
    }
}

