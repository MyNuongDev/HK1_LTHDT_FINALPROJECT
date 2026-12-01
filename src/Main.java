import java.sql.Date;

public class Main {
	public static void main(String[] args) {
		
		
		ConnectionDB cn = new ConnectionDB();
		
		Management m = new Management(cn);
		
		m.insert("INSERT INTO Employee"
				+"(Fullname, DateOfBirth, Gender, PhoneNumber, Email, Address, HireDate, DepartmentID, PositionID, Status) " 
				+"Values(?,?,?,?,?,?,?,?,?,?)",
				"Nguuyen Ngoc Nhu",
				Date.valueOf("2000-05-15"),
			    true,
			    "0901234567",
			    "a@gmail.com",
			    "Da Nang",
			    Date.valueOf("2026-12-01"),
			    1,
			    3,
			    "Active");
				
				
		m.update("UPDATE Salary SET Bonus = ? WHERE salaryID =?", 
				2500000,
				1); 
					
		m.search("SELECT fullName=? FROM Employee WHERE employeeID=?", 
				"Nguyen Van Minh",
				9);
		
	
		m.delete("DELETE FROM Employee WHERE employeeID =? ", 11);
		
	}

}
