package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modele.Livre;

public class LivreDAO {
	

	public Livre trouverLivreParId(int idLivre) {
		String sql = "SELECT * FROM Livres WHERE id_livre = ?";
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			conn = ConnexionSQLite.getConnection();
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, idLivre);
			rs = pstmt.executeQuery();
			
			if (rs.next()) {
						
				return new Livre(
						rs.getInt("id_livre"), 
						rs.getString("titre"),
						rs.getString("auteur"),
						rs.getString("edition"),
						rs.getString("date_parution"),
						rs.getInt("nombre_pages")
				);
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
