package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import modele.Emprunt;
import modele.Exemplaire;
import modele.Usager;

public class EmpruntDAO {
	
	public void sauvegarder(Emprunt empruntActuel, Usager utilisateurActuel) {
		String sql = "INSERT INTO Emprunts (date_emprunt, date_retour, num_compte) VALUES (?,?,?)";
		String sql2 = "INSERT INTO EmpruntExemplaire (id_emprunt, rfid) VALUES (?,?)";
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		
		try {
			conn = ConnexionSQLite.getConnection();
			pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			conn.setAutoCommit(false);
			
			LocalDate date = empruntActuel.getDateEmprunt();
			Date sqlDate = Date.valueOf(date);
			pstmt.setDate(1, sqlDate);
			
			date = empruntActuel.getDateRetour();
			sqlDate = Date.valueOf(date);
			pstmt.setDate(2, sqlDate);
			
			pstmt.setString(3, utilisateurActuel.getNumCompte());
			
			pstmt.executeUpdate();
			rs = pstmt.getGeneratedKeys();
			if(rs.next()) {
				empruntActuel.setIdEmprunt(rs.getInt(1));
			}
			
			pstmt.close();
			
			pstmt = conn.prepareStatement(sql2);
			
			for(Exemplaire ex : empruntActuel.getExemplaires()) {
				pstmt.setInt(1, empruntActuel.getIdEmprunt());
				pstmt.setInt(2, ex.getRFID());
				pstmt.executeUpdate();
			}
			conn.commit();
		} catch (SQLException e) {
            System.err.println(e.getMessage());
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Rollback échoué: " + ex.getMessage());
            }
        } finally {
        	try { if (rs != null) rs.close();} catch (SQLException ignored) {}
            try { if (pstmt != null) pstmt.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
		
		
	}
}

		