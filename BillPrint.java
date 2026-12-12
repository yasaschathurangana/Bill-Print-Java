import java.util.*;
class BillPrint{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		
		//Print Welcome Bar
		System.out.println("=================================================================================");
		System.out.println("__          __  _                            _          _ __  __            _");
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\ | __/ _ \\  | | |\\/| |/ _` | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || (_) | | | |  | | (_| | |  | |_");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|  \\__\\___/  |_|_|  |_|\\__,_|_|   \\__|");
		System.out.println();
		System.out.println("=================================================================================");
		System.out.println();
		
		//Get Customer Details
		System.out.print("Enter Customer Phone Number - ");
		String phone=input.next();
		System.out.println();
		System.out.print("Enter Customer Name         - ");
		String cust_name=input.next();
		System.out.println();
		System.out.println();
		System.out.println("=================================================================================");
		System.out.println();
		
		//item Prices
		double Basmathi_Price=250.00;
		double Dhal_Price=180.00;
		double Sugar_Price=150.00;
		double Highland_Price=1200.00;
		double Yoghurt_Price=50.00;
		double Flour_Price=120.00;
		double Soap_Price=160.00;
		
		//Get Quantities
		System.out.print("Basmathi Qty(kg)   - ");
		int Basmathi=input.nextInt();
		System.out.println();
		System.out.print("Dhal Qty(kg)       - ");
		int Dhal=input.nextInt();
		System.out.println();
		System.out.print("Sugar Qty(kg)      - ");
		int Sugar=input.nextInt();
		System.out.println();
		System.out.print("Highland Qty(kg)   - ");
		int Highland=input.nextInt();
		System.out.println();
		System.out.print("Yoghurt Qty(kg)    - ");
		int Yoghurt=input.nextInt();
		System.out.println();
		System.out.print("Flour Qty(kg)      - ");
		int Flour=input.nextInt();
		System.out.println();
		System.out.print("Soap Qty(kg)       - ");
		int Soap=input.nextInt();
		
		//Calculate Prices
		double Basmathi_total=Basmathi*Basmathi_Price;
		double Dhal_total=Dhal*Dhal_Price;
		double Sugar_total=Sugar*Sugar_Price;
		double Highland_total=Highland*Highland_Price;
		double Yoghurt_total=Yoghurt*Yoghurt_Price;
		double Flour_total=Flour*Flour_Price;
		double Soap_total=Soap*Soap_Price;

		//Total Bill Value
		double Total=Basmathi_total+Dhal_total+Sugar_total+Highland_total+Yoghurt_total+Flour_total+Soap_total;

		//Add Discount
		double discount=Total*0.10;

		//Final Bill Value
		double Bill=Total-discount;
		
		//Print Bill
		System.out.println();
		System.out.println();
		System.out.println("+------------------------------------------------------------------------------+");
		System.out.println("|                      _    __  __          _____ _______                      |");
		System.out.println("|                     (_)  |  \\/  |   /\\   |  __ \\__   __|                     |");
		System.out.println("|                      _   | \\  / |  /  \\  | |__) | | |                        |");
		System.out.println("|                     | |  | |\\/| | / /\\ \\ |  _  /  | |                        |");
		System.out.println("|                     | |  | |  | |/ ____ \\| | \\ \\  | |                        |");
		System.out.println("|                     |_|  |_|  |_/_/    \\_\\_|  \\_\\ |_|                        |");
		System.out.println("|                           225,Galle Road,Panadura.                           |");
		System.out.println("|                                                                              |");
		System.out.println("+------------------------------------------------------------------------------+");
		System.out.printf ("|                              # Tel  : %-39s| \n",phone);
		System.out.printf ("|                              # Name : %-39s| \n",cust_name);
		System.out.println("+-----------------------+-------------+--------------------+-------------------+");
		System.out.printf ("|                       |     Qty     |     unit price     |       Price       | \n");
		System.out.println("+-----------------------+-------------+--------------------+-------------------+");
		System.out.printf ("| # Basmathi            |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Basmathi,Basmathi_Price,Basmathi_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.printf ("| # Dhal                |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Dhal,Dhal_Price,Dhal_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.printf ("| # Sugar               |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Sugar,Sugar_Price,Sugar_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.printf ("| # Highland            |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Highland,Highland_Price,Highland_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.printf ("| # Yoghurt             |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Yoghurt,Yoghurt_Price,Yoghurt_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.printf ("| # Flour               |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Flour,Flour_Price,Flour_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.printf ("| # Soap                |      %-4d   |         %-8.1f   |        %-8.1f   | \n",Soap,Soap_Price,Soap_total);
		System.out.println("|                       |             |                    |                   |");
		System.out.println("+-----------------------+-------------+--------------------+-------------------+");
		System.out.printf ("|                                     |   Total            |          %-8.1f | \n",Total);
		System.out.println("|                                     +--------------------+-------------------+");
		System.out.printf ("|                                     |   discount(10%%)    |          %-8.1f | \n",discount);
		System.out.println("|                                     +--------------------+-------------------+");
		System.out.printf ("|                                     |   Price            |          %-8.1f | \n",Bill);
		System.out.println("+-------------------------------------+--------------------+-------------------+");
		
		System.out.println('\n');
		
		System.out.print("Enter customer given amount - ");
		double cash = input.nextDouble();
		
		int change = (int) (cash - Bill);
		
		System.out.println('\n');
		
		System.out.println("+---------------------+-----------------------+");
		System.out.printf ("|   %-18s|       %-16.1f|\n","Net Amount", Bill);
		System.out.println("+---------------------+-----------------------+");
		System.out.printf ("|   %-18s|       %-16.1f|\n","Cash", cash);
		System.out.println("+---------------------+-----------------------+");
		System.out.printf ("|   %-18s|       %-16d|\n","Change", change);
		System.out.println("+---------------------+-----------------------+");
		
		System.out.println('\n');
	}
}
