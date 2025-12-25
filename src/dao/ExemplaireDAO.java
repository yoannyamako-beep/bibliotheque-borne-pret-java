package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import modele.Exemplaire;
import modele.Livre;

public class ExemplaireDAO {
	private final LivreDAO livreDAO = new LivreDAO();
	
	public Exemplaire trouverExemplaireParRFID(int codeRFID) {
		String sql = "SELECT * FROM Exemplaires WHERE rfid = ?";
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			conn = ConnexionSQLite.getConnection();
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, codeRFID);
			rs = pstmt.executeQuery();
			
			if (rs.next()) {
				int rfid = rs.getInt("rfid");
				int idLivre = rs.getInt("id_livre");
				boolean disponible = rs.getBoolean("disponible");
				
				Livre livre = livreDAO.trouverLivreParId(idLivre);
				
				return new Exemplaire(rfid, disponible, livre);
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
	
    public void mettreAJour(Exemplaire ex) {
        String sql = "UPDATE Exemplaires SET disponible = ? WHERE rfid = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = ConnexionSQLite.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setBoolean(1, ex.getDisponible());
            pstmt.setInt(2, ex.getRFID());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
}