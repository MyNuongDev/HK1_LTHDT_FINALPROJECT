
import java.time.LocalTime;
import java.math.BigDecimal;
import java.sql.Date;

public class Attendance {
	
	private int attendanceID;
	private int employeeID;
	private Date workDate;
	private LocalTime checkIn;
	private LocalTime checkOut;
	private BigDecimal workingHours;
	
	
	public Attendance() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Attendance(int attendanceID, int employeeID, Date workDate, LocalTime checkIn, LocalTime checkOut,
			BigDecimal workingHours) {
		super();
		this.attendanceID = attendanceID;
		this.employeeID = employeeID;
		this.workDate = workDate;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
		this.workingHours = workingHours;
	}


	public int getAttendanceID() {
		return attendanceID;
	}


	public void setAttendanceID(int attendanceID) {
		this.attendanceID = attendanceID;
	}


	public int getEmployeeID() {
		return employeeID;
	}


	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}


	public Date getWorkDate() {
		return workDate;
	}


	public void setWorkDate(Date workDate) {
		this.workDate = workDate;
	}


	public LocalTime getCheckIn() {
		return checkIn;
	}


	public void setCheckIn(LocalTime checkIn) {
		this.checkIn = checkIn;
	}


	public LocalTime getCheckOut() {
		return checkOut;
	}


	public void setCheckOut(LocalTime checkOut) {
		this.checkOut = checkOut;
	}


	public BigDecimal getWorkingHours() {
		return workingHours;
	}


	public void setWorkingHours(BigDecimal workingHours) {
		this.workingHours = workingHours;
	}


	@Override
	public String toString() {
		return "Attendance [attendanceID=" + attendanceID + ", employeeID=" + employeeID + ", workDate=" + workDate
				+ ", checkIn=" + checkIn + ", checkOut=" + checkOut + ", workingHours=" + workingHours + "]";
	}
	
	
	

}
