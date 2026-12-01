
import java.sql.Date;

public class Contract {
	
	private int contractID;
	private int employeeID;
	private String contractType;
	private Date startDate;
	private Date endDate;
	private String status;
	
	public Contract() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Contract(int contractID, int employeeID, String contractType, Date startDate, Date endDate, String status) {
		super();
		this.contractID = contractID;
		this.employeeID = employeeID;
		this.contractType = contractType;
		this.startDate = startDate;
		this.endDate = endDate;
		this.status = status;
	}

	public int getContractID() {
		return contractID;
	}

	public void setContractID(int contractID) {
		this.contractID = contractID;
	}

	public int getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}

	public String getContractType() {
		return contractType;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Contract [contractID=" + contractID + ", employeeID=" + employeeID + ", contractType=" + contractType
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", Status=" + status + "]";
	}
	
	

}
