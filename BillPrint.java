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
	}
}
