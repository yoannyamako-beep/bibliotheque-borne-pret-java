package dao;

import java.sql.*;

import modele.Usager;

public class UsagerDAO {
	
	
	public Usager trouverUsager(String numCompte) {
		String sql = "SELECT * FROM Usagers WHERE num_compte = ?";
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			conn = ConnexionSQLite.getConnection();
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, numCompte);
			rs = pstmt.executeQuery();
			
			if (rs.next()) {			
	            return new Usager(rs.getString(1), rs.getInt(2), rs.getString(3));
	        }

			
		} catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
        	try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
		
		return null;
	}
}
