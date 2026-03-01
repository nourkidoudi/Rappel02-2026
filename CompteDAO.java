import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompteDAO {
    
    public static List<Compte> getAllComptes() throws SQLException {
        List<Compte> comptes = new ArrayList<>();
        String sql = "SELECT id, proprietaire, solde FROM comptes";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String proprietaire = rs.getString("proprietaire");
                double solde = rs.getDouble("solde");
                comptes.add(new Compte(id, proprietaire, solde));
            }
        }
        return comptes;
    }
    
    public static Compte getCompteById(int id) throws SQLException {
        String sql = "SELECT id, proprietaire, solde FROM comptes WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Compte(
                        rs.getInt("id"),
                        rs.getString("proprietaire"),
                        rs.getDouble("solde")
                    );
                }
            }
        }
        return null;
    }
    
    public static void addCompte(Compte compte) throws SQLException {
        String sql = "INSERT INTO comptes (id, proprietaire, solde) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, compte.getId());
            pstmt.setString(2, compte.getProprietaire());
            pstmt.setDouble(3, compte.getSolde());
            pstmt.executeUpdate();
        }
    }
    
    public static void updateCompte(Compte compte) throws SQLException {
        String sql = "UPDATE comptes SET proprietaire = ?, solde = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, compte.getProprietaire());
            pstmt.setDouble(2, compte.getSolde());
            pstmt.setInt(3, compte.getId());
            pstmt.executeUpdate();
        }
    }
    
    public static void deleteCompte(int id) throws SQLException {
        String sql = "DELETE FROM comptes WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}
