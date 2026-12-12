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
	}
}
