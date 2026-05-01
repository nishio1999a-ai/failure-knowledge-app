package dao;

import java.sql.Connection; //DBと接続するために使う
import java.sql.DriverManager; //DBへ接続する命令を使うために必要
import java.sql.PreparedStatement;//SQL文を安全に実行するために使う
import java.sql.ResultSet;
import java.sql.SQLException; //DB関係のエラーを扱うために使う
import java.util.ArrayList;
import java.util.List;

import model.Memo;

public class MemoDAO {
	public void insert(Memo memo) {
		int userId = memo.getUserId();
		String content = memo.getContent();

		String sql = "INSERT INTO memos (user_id, content) VALUES (?, ?)"; //memosテーブルのuser_id列とcontent列に値を登録するSQL文
																			// VALUES (?, ?) の ? には後から値を入れる
		PreparedStatement ps = null;// SQLを実行するためのPreparedStatementを入れる変数
		Connection conn = null;// DBとの接続情報を入れる変数

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");//MySQLのJDBCドライバを読み込む

			conn = DriverManager.getConnection(//データベースに接続
					"jdbc:mysql://localhost:3306/failure_knowledge_db",
					"root",
					"nishio240");

			ps = conn.prepareStatement(sql);//SQLをDBに届けるPreparedStatementインスタンスを取得

			ps.setInt(1, userId);//String sqlの1番目の?にuserIdを入れている
			ps.setString(2, content);//String sqlの2番目の?にcontentを入れている
			ps.executeUpdate();//INSERT/UPDATE/DELETEを実行する命令

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

		finally {//finallyに書く理由・エラーが出た時にcloseされない・接続が残る・不具合の原因になる
			try {
				if (ps != null) {//「nullじゃなかった時閉じる」のは、まだ作られていないものを閉じようとしてエラーになるのを防ぐため
					ps.close();
				}
				if (conn != null) {
					conn.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public List<Memo> findAll() {
		List<Memo> memoList = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(//DB接続
				"jdbc:mysql://localhost:3306/failure_knowledge_db", "root", "nishio240")) {

			String sql = "SELECT memo_id, user_id, content, created_at "
			           + "FROM memos "
			           + "WHERE memo_id NOT IN (SELECT memo_id FROM failure_logs) "
			           + "ORDER BY created_at DESC";
			PreparedStatement ps = conn.prepareStatement(sql);//SQL文を実行できる形に準備する

			ResultSet rs = ps.executeQuery();//SQL実行。結果を変数rsに代入

			while (rs.next()) {
				Memo memo = new Memo();
				memo.setMemoId(rs.getInt("memo_id"));
				memo.setUserId(rs.getInt("user_id"));
				memo.setContent(rs.getString("content"));
				memo.setCreatedAt(rs.getTimestamp("created_at"));

				memoList.add(memo);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return memoList;
	}
	
	public void delete(int memoId) {//メモを削除するメソッド　memo_Idを指定→その行を削除
	    String sql = "DELETE FROM memos WHERE memo_id = ?";

	    try (Connection conn = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/failure_knowledge_db",
	            "root",
	            "nishio240")) {

	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, memoId);
	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void update(int memoId, String content) {//編集機能
	    String sql = "UPDATE memos SET content = ? WHERE memo_id = ?";

	    try (Connection conn = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/failure_knowledge_db",
	            "root",
	            "nishio240")) {

	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, content);
	        ps.setInt(2, memoId);

	        ps.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public Memo findMemoById(int memoId) {
	    Memo memo = null;

	    try (Connection conn = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/failure_knowledge_db",
	            "root",
	            "nishio240")) {

	        String sql = "SELECT memo_id, user_id, content, created_at FROM memos WHERE memo_id = ?";//SQLで指定したmemoIdと一致する行だけください
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, memoId);

	        ResultSet rs = ps.executeQuery();//SQL実行。結果を変数rsに代入

	        if (rs.next()) {//nextメソッド・・・次の行に移動するメソッド　ResultSet・・・まだどの行も見ていない（1行目の手前にいる）
	            memo = new Memo();
	            memo.setMemoId(rs.getInt("memo_id"));
	            memo.setUserId(rs.getInt("user_id"));
	            memo.setContent(rs.getString("content"));
	            memo.setCreatedAt(rs.getTimestamp("created_at"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return memo;
	}

}
