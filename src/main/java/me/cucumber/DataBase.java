package me.cucumber;

import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DataBase {
    private Connection conn;

    public DataBase(){
        try{
            File dbfile = new File("plugins/CursedCodes/database.db");
            if(!dbfile.exists()){
                dbfile.getParentFile().mkdirs();
                dbfile.createNewFile();
            }
            conn = DriverManager.getConnection("jdbc:sqlite:plugins/CursedCodes/database.db");
            createTable();
        }
        catch (SQLException | IOException e){
            e.printStackTrace();
        }
    }

    public void createTable(){
        String sql = "CREATE TABLE IF NOT EXISTS players (" +
                "nickname VARCHAR(16)," +
                "code VARCHAR" +
                ")";
        try(Statement st = conn.createStatement()){
            st.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setCode(String nickname, String code){
        String sql = "REPLACE INTO players (nickname, code) VALUES (?, ?)";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, nickname);
            ps.setString(2, code);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean hasPlayer(String nickname){
        String sql = "SELECT 1 FROM players WHERE nickname = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, nickname);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map.Entry<String, Integer>> getTop() {
        String sql = "SELECT code, COUNT(*) AS uses FROM players GROUP BY code ORDER BY uses DESC";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);

            List<Map.Entry<String, Integer>> top = new ArrayList<>();
            while (rs.next()) {
                top.add(Map.entry(rs.getString("code"), rs.getInt("uses")));
            }
            return top;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getPlayer(String nickname){
        String sql = "SELECT code FROM players WHERE nickname = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, nickname);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return rs.getString("code");
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
