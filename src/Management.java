
import java.sql.*;

public class Management {
	
	private Connection con;

	public Management(ConnectionDB cn) {
		this.con = cn.con;
	}
	
	public void insert(String sql, Object...values) {
		try {
			
			PreparedStatement ps = con.prepareStatement(sql);
			for(int i=0; i<values.length; i++) {
				ps.setObject(i+1, values[i]);
			}
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("Add successfully!");
			}
			ps.close();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	
	public void delete(String sql, Object...values) {
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			for(int i=0; i<values.length;i++) {
				ps.setObject(i+1, values[i]);
			}
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("Delete successfully");
			}else {
				System.out.println("No data found");
			}
			ps.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	public void update(String sql, Object...values) {
		try {
			PreparedStatement ps = con.prepareStatement(sql);
			for(int i=0; i<values.length;i++) {
				ps.setObject(i+1, values[i]);
			}
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("Update successfully");
			}else {
				System.out.println("No data found");
			}
			ps.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deleteCondition(String tableName, String condition, Object...values) {
		try {
			String sql = "DELETE FROM " + tableName + "WHERE" + condition;
			PreparedStatement ps = con.prepareStatement(sql);
			for(int i=0; i<values.length;i++) {
				ps.setObject(i+1, values[i]);
			}
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("Delete successfully");
				System.out.println("No data found");
			}
			ps.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	  public void search(String sql, Object... values) {
	        try {
	            PreparedStatement ps = con.prepareStatement(sql);

	            for (int i = 0; i < values.length; i++) {
	                ps.setObject(i + 1, values[i]);
	            }

	            ResultSet rs = ps.executeQuery();
	            ResultSetMetaData meta = rs.getMetaData();
	            int colCount = meta.getColumnCount();

	            boolean found = false;
	            while (rs.next()) {
	                found = true;
	                for (int i = 1; i <= colCount; i++) {
	                    System.out.print(meta.getColumnName(i) + ": " + rs.getObject(i) + " | ");
	                }
	                System.out.println();
	            }

	            if (!found) {
	                System.out.println("No data found!");
	            }

	            rs.close();
	            ps.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	
}