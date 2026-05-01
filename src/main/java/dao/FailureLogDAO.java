package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.FailureLog;

public class FailureLogDAO {

    public void insert(FailureLog log) {

        String sql = "INSERT INTO failure_logs (user_id, memo_id, title, cause, solution, category) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/failure_knowledge_db",
                "root",
                "nishio240")) {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, log.getUserId());
            ps.setInt(2, log.getMemoId());
            ps.setString(3, log.getTitle());
            ps.setString(4, log.getCause());
            ps.setString(5, log.getSolution());
            ps.setString(6, log.getCategory());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<FailureLog> findAll() {//全件取得
        List<FailureLog> logList = new ArrayList<>();

        String sql = "SELECT log_id, user_id, memo_id, title, cause, solution, category, created_at "
                   + "FROM failure_logs ORDER BY created_at DESC";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/failure_knowledge_db",
                "root",
                "nishio240")) {

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                FailureLog log = new FailureLog();

                log.setLogId(rs.getInt("log_id"));
                log.setUserId(rs.getInt("user_id"));
                log.setMemoId(rs.getInt("memo_id"));
                log.setTitle(rs.getString("title"));
                log.setCause(rs.getString("cause"));
                log.setSolution(rs.getString("solution"));
                log.setCategory(rs.getString("category"));
                log.setCreatedAt(rs.getTimestamp("created_at"));

                logList.add(log);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return logList;
    }
}