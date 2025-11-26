package studentCRUD;

import java.sql.Connection;
import java.util.*;


public class Main {

	public static void main(String[] args) throws Exception {
		
		
		Connection con = ConnectionCreate.createConnection();
		
		Scanner sc = new Scanner(System.in);
		while(true) {
		
		System.out.println("1 -> SHOW DATA");
		System.out.println("2 -> ADD DATA");
		System.out.println("3 -> DELETE DATA");
		System.out.println("4 -> UPDATE DATA");
		System.out.println("5 -> EXIT");
		
		System.out.print("ENTER A CHOICE: ");
		int ch = sc.nextInt();
		
		
		
		CrudOperations co = new CrudOperations();
		
		
			switch(ch) {
			case 1 :
				co.getDetails(con);
				break;
				
			case 2:
				co.addData(con);
				break;
				
			case 3:
				co.deleteData(con);
				break;
				
			case 4:
				co.updateData(con);
				break;
				
			case 5:
				return;
				
			default:
				System.out.println("ENTER A VALID CHOICE");
				break;
			}
		}
		
		
		
	}

}
