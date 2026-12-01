
import java.sql.Date;

public class Employee {
	
	private int employeeID;
	private String fullName;
	private Date dateOfBirth;
	private boolean gender;
	private String phoneNumber;
	private String email;
	private String address;
	private Date hireDate;
	private int departmentID;
	private int positionID;
	private String status;
	
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Employee(int employeeID, String fullName, Date dateOfBirth, boolean gender, String phoneNumber, String email,
			String address, Date hireDate, int departmentID, int positionID, String status) {
		super();
		this.employeeID = employeeID;
		this.fullName = fullName;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.address = address;
		this.hireDate = hireDate;
		this.departmentID = departmentID;
		this.positionID = positionID;
		this.status = status;
	}


	public int getEmployeeID() {
		return employeeID;
	}


	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}


	public String getFullName() {
		return fullName;
	}


	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	public Date getDateOfBirth() {
		return dateOfBirth;
	}


	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}


	public boolean isGender() {
		return gender;
	}


	public void setGender(boolean gender) {
		this.gender = gender;
	}


	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public Date getHireDate() {
		return hireDate;
	}


	public void setHireDate(Date hireDate) {
		this.hireDate = hireDate;
	}


	public int getDepartmentID() {
		return departmentID;
	}


	public void setDepartmentID(int departmentID) {
		this.departmentID = departmentID;
	}


	public int getPositionID() {
		return positionID;
	}


	public void setPositionID(int positionID) {
		this.positionID = positionID;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "Employee [employeeID=" + employeeID + ", fullName=" + fullName + ", dateOfBirth=" + dateOfBirth
				+ ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", email=" + email + ", address=" + address
				+ ", hireDate=" + hireDate + ", departmentID=" + departmentID + ", positionID=" + positionID
				+ ", status=" + status + "]";
	}
	
	
	
	

}
