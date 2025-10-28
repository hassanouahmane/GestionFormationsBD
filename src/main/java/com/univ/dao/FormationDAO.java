package com.univ.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.univ.model.Formation;

public class FormationDAO {
	
//paramettre de connexiion
	private static final String URL = "jdbc:mysql://localhost:3306/Gestion_formation";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 
    
    
    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL introuvable", e);
        }
    }
    
    
    // ajouter une formation 
    public boolean ajouter(Formation formation) {
        String sql = "INSERT INTO formations (titre,formateur,duree_heures,prix) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, formation.getTitre());
            stmt.setString(2, formation.getFormateur());
            stmt.setString(3, formation.getDuree_heures());
            stmt.setString(4, formation.getPrix());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Lister Formation
    public List<Formation> lister() {
        List<Formation> formations = new ArrayList<>();
        String sql = "SELECT * FROM formations ORDER BY id DESC";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Formation formation = new Formation(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("formateur"),
                    rs.getString("duree_heures"),
                    rs.getString("prix")
                    
                );
                formations.add(formation);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return formations;
    }
    
    // supprimer id 
    public boolean supprimer(int id) {
        String sql = "DELETE FROM formations WHERE id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
}
