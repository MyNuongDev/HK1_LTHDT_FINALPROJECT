
import java.sql.Date;

public class LeaveRequest {
	
	private int leaveID;
	private int employeeID;
	private Date startDate;
	private Date endDate;
	private String reasons;
	private String status;
	
	
	public LeaveRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public LeaveRequest(int leaveID, int employeeID, Date startDate, Date endDate, String reasons, String status) {
		super();
		this.leaveID = leaveID;
		this.employeeID = employeeID;
		this.startDate = startDate;
		this.endDate = endDate;
		this.reasons = reasons;
		this.status = status;
	}
	
	
	public int getLeaveID() {
		return leaveID;
	}
	
	public void setLeaveID(int leaveID) {
		this.leaveID = leaveID;
	}
	
	public int getEmployeeID() {
		return employeeID;
	}
	
	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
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
	
	public String getReasons() {
		return reasons;
	}
	
	public void setReasons(String reasons) {
		this.reasons = reasons;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	@Override
	public String toString() {
		return "LeaveRequest [leaveID=" + leaveID + ", employeeID=" + employeeID + ", startDate=" + startDate
				+ ", endDate=" + endDate + ", reasons=" + reasons + ", status=" + status + "]";
	}
	
	
}
