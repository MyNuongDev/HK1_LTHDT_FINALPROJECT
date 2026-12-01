import java.math.BigDecimal;

public class Position {
	
	private int positionID;
	private String positionName;
	private BigDecimal baseSalary;
	
	public Position() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Position(int positionID, String positionName, BigDecimal baseSalary) {
		super();
		this.positionID = positionID;
		this.positionName = positionName;
		this.baseSalary = baseSalary;
	}

	public int getPositionID() {
		return positionID;
	}

	public void setPositionID(int positionID) {
		this.positionID = positionID;
	}

	public String getPositionName() {
		return positionName;
	}

	public void setPositionName(String positionName) {
		this.positionName = positionName;
	}

	public BigDecimal getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(BigDecimal baseSalary) {
		this.baseSalary = baseSalary;
	}

	@Override
	public String toString() {
		return "Position [positionID=" + positionID + ", positionName=" + positionName + ", baseSalary=" + baseSalary
				+ "]";
	}
	
	
	
	

}
