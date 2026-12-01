import java.util.ArrayList;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalTime;

public class ConnectionDB {
	
	Connection con;
	Statement stmt;
	
	ArrayList<Employee> listEmp = new ArrayList<Employee>();
	ArrayList<Department> listDep = new ArrayList<Department>();
	ArrayList<Position> listPos = new ArrayList<Position>();
	ArrayList<Contract> listCon = new ArrayList<Contract>();
	ArrayList<Attendance> listAtd = new ArrayList<Attendance>();
	ArrayList<LeaveRequest> listLe = new ArrayList<LeaveRequest>();
	ArrayList<Salary> listSa = new ArrayList<Salary>(); 
	
	
	public ConnectionDB() {
		
		try {
			this.con = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;"
					+ "databaseName=HumanResources;" 
					+ "encrypt=true;"
					+ "integratedSecurity=true;"
					+ "trustServerCertificate=true;");
			
			this.stmt = con.createStatement();
		
			
			String sql1 = "select * from Employee";
			ResultSet rs1 = stmt.executeQuery(sql1);
			
			while (rs1.next()) {

                int employeeID = rs1.getInt(1);
                String fullName = rs1.getNString(2);
                Date dateOfBirth = rs1.getDate(3);
                boolean gender = rs1.getBoolean(4);
                String phoneNumber = rs1.getString(5);
            	String email = rs1.getString(6);
            	String address = rs1.getString(7);
            	Date hireDate = rs1.getDate(8);
            	int departmentID = rs1.getInt(9);
            	int positionID = rs1.getInt(10);
            	String status = rs1.getNString(11);
            	
                Employee e = new Employee(employeeID,  fullName, dateOfBirth, gender, phoneNumber, email,
            			 address, hireDate, departmentID, positionID, status);
                listEmp.add(e);

                System.out.println(e);
  
            }
			
			
			String sql2 = "select * from Department";
			ResultSet rs2 = stmt.executeQuery(sql2);
			
			while (rs2.next()) {
				
				int departmentID = rs2.getInt(1);
				String departmentName = rs2.getNString(2);
				int managerID = rs2.getInt(3);
				
				Department d  = new Department(departmentID, departmentName, managerID);
				listDep.add(d);
				
				System.out.println(d);
			}
			
			
			String sql3 = "select * from Position";
			ResultSet rs3 = stmt.executeQuery(sql3);
			
			while (rs3.next()){
				int positionID = rs3.getInt(1);
				String positionName = rs3.getNString(2);
				BigDecimal baseSalary = rs3.getBigDecimal(3);
				
				Position p = new Position( positionID, positionName, baseSalary);
				listPos.add(p);
				
				System.out.println(p);
			}
			
			
			String sql4 = "select * from Contract";
			ResultSet rs4 = stmt.executeQuery(sql4);
			
			while (rs4.next()) {
				int contractID = rs4.getInt(1);
				int employeeID = rs4.getInt(2);
				String contractType = rs4.getNString(3);
				Date startDate = rs4.getDate(4);
				Date endDate = rs4.getDate(5);
				String status = rs4.getNString(6);
				
				Contract ct = new Contract(contractID, employeeID, contractType, startDate, endDate, status);
				listCon.add(ct);
				
				System.out.println(ct);
			}
			
			
			String sql5 = "select * from Attendance";
			ResultSet rs5 = stmt.executeQuery(sql5);

			while (rs5.next()) {
			    int attendanceID = rs5.getInt(1);
			    int employeeID = rs5.getInt(2);
			    Date workDate = rs5.getDate(3);
			    LocalTime checkIn = rs5.getTime(4).toLocalTime();
			    LocalTime checkOut = rs5.getTime(5).toLocalTime();
			    BigDecimal workingHours = rs5.getBigDecimal(6);

			    Attendance a = new Attendance(attendanceID, employeeID, workDate, checkIn, checkOut, workingHours); 
			    listAtd.add(a);
			    
			    System.out.println(a);
			}
			
			
			
			String sql6 = "select * from LeaveRequest";
			ResultSet rs6 = stmt.executeQuery(sql6);

			while (rs6.next()) {
			    int leaveID = rs6.getInt(1);
			    int employeeID = rs6.getInt(2);
			    Date startDate = rs6.getDate(3);
			    Date endDate = rs6.getDate(4);
			    String reason = rs6.getNString(5);
			    String status = rs6.getNString(6);

			    LeaveRequest l = new LeaveRequest(
			        leaveID, employeeID, startDate,
			        endDate, reason, status
			    );

			    listLe.add(l);
			    System.out.println(l);
			}
			

			
			String sql7 = "select * from Salary";
			ResultSet rs7 = stmt.executeQuery(sql7);

			while (rs7.next()) {
			    int salaryID = rs7.getInt(1);
			    int employeeID = rs7.getInt(2);
			    int month = rs7.getInt(3);
			    int year = rs7.getInt(4);
			    BigDecimal basicSalary = rs7.getBigDecimal(5);
			    BigDecimal bonus = rs7.getBigDecimal(6);
			    BigDecimal deduction = rs7.getBigDecimal(7);
			    BigDecimal netSalary = rs7.getBigDecimal(8);

			    Salary s = new Salary(
			        salaryID, employeeID, month, year,
			        basicSalary, bonus, deduction, netSalary
			    );

			    listSa.add(s);
			    System.out.println(s);
			}
			
	
			rs1.close();
			rs2.close();
			rs3.close();
			rs4.close();
			rs5.close();
			rs6.close();
			rs7.close();
			stmt.close();
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}
	
	
}
