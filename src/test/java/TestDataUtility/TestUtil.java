package TestDataUtility;

import java.util.ArrayList;

import com.excel.utility.Xls_Reader;


public class TestUtil {

	static Xls_Reader reader;
	
	public static ArrayList<Object[]> getDataFromExcel() {
		
		ArrayList<Object[]> myData = new ArrayList<Object[]>();
		try {
			reader = new Xls_Reader("F:\\workspace\\GAuthSubscription\\GAuthSubscription\\src\\test\\java\\gAuthSubscriptions\\testData\\TestData.xlsx");
		}catch (Exception e) {
			e.printStackTrace();
		}
		for(int rowNum =2; rowNum <= reader.getRowCount("TS001"); rowNum++) {
			
			String url = reader.getCellData("TS001", "URL", rowNum);
			String username = reader.getCellData("TS001", "Username", rowNum);
			String password = reader.getCellData("TS001", "Password", rowNum);
			String firstName = reader.getCellData("TS001", "FirstName", rowNum);
			String lastName = reader.getCellData("TS001", "LastName", rowNum);
			String address1 = reader.getCellData("TS001", "AddressLine 1", rowNum);
			String address2 = reader.getCellData("TS001", "AddressLine 2", rowNum);
			String address3 = reader.getCellData("TS001", "AddressLine 3", rowNum);
			String postalCode = reader.getCellData("TS001", "Postal Code", rowNum);
			String city = reader.getCellData("TS001", "City", rowNum);
			String state = reader.getCellData("TS001", "State", rowNum);
			String phoneNumber = reader.getCellData("TS001", "Phone Number", rowNum);
			String mobileNumber = reader.getCellData("TS001", "Mobile Number", rowNum);
			String testUserDescription = reader.getCellData("TS001", "Test User Description", rowNum);
			String authenticationEmail = reader.getCellData("TS001", "Authentication email (user name)", rowNum);
			String authPassword = reader.getCellData("TS001", "Auth Password", rowNum);
			String countryCodeOverride = reader.getCellData("TS001", "Country Code Override", rowNum);
			
			Object ob[] = {url, username, password, firstName, lastName, address1, address2, address3,  postalCode,
					city, state, phoneNumber, mobileNumber, testUserDescription, authenticationEmail, authPassword, 
					countryCodeOverride};
			
			myData.add(ob);
		}
		return myData;
	}
	
	public static void main(String[] args) {
		TestUtil rv = new TestUtil();
		System.out.println((String)rv.getDataFromExcel().get(0)[3]);
	}
	
}
