import java.math.BigDecimal;

public class Salary {
	
	private int salaryID;
	private int employeeID;
	private int month;
	private int year;
	private BigDecimal basicSalary;
	private BigDecimal bonus ;
	private BigDecimal deduction;
	private BigDecimal netSalary;
	
	
	public Salary() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Salary(int salaryID, int employeeID, int month, int year, BigDecimal basicSalary, BigDecimal bonus,
			BigDecimal deduction, BigDecimal netSalary) {
		super();
		this.salaryID = salaryID;
		this.employeeID = employeeID;
		this.month = month;
		this.year = year;
		this.basicSalary = basicSalary;
		this.bonus = bonus;
		this.deduction = deduction;
		this.netSalary = netSalary;
	}


	public int getSalaryID() {
		return salaryID;
	}


	public void setSalaryID(int salaryID) {
		this.salaryID = salaryID;
	}


	public int getEmployeeID() {
		return employeeID;
	}


	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}


	public int getMonth() {
		return month;
	}


	public void setMonth(int month) {
		this.month = month;
	}


	public int getYear() {
		return year;
	}


	public void setYear(int year) {
		this.year = year;
	}


	public BigDecimal getBasicSalary() {
		return basicSalary;
	}


	public void setBasicSalary(BigDecimal basicSalary) {
		this.basicSalary = basicSalary;
	}


	public BigDecimal getBonus() {
		return bonus;
	}


	public void setBonus(BigDecimal bonus) {
		this.bonus = bonus;
	}


	public BigDecimal getDeduction() {
		return deduction;
	}


	public void setDeduction(BigDecimal deduction) {
		this.deduction = deduction;
	}


	public BigDecimal getNetSalary() {
		return netSalary;
	}


	public void setNetSalary(BigDecimal netSalary) {
		this.netSalary = netSalary;
	}


	@Override
	public String toString() {
		return "Salary [salaryID=" + salaryID + ", employeeID=" + employeeID + ", month=" + month + ", year=" + year
				+ ", basicSalary=" + basicSalary + ", bonus=" + bonus + ", deduction=" + deduction + ", netSalary="
				+ netSalary + "]";
	}
	
	

}
