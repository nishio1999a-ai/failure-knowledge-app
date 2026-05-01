package test;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBTest {

	public static void main(String[] args) {
	// TODO 自動生成されたメソッド・スタブ
		String url = "jdbc:mysql://localhost:3306/failure_knowledge_db?useSSL=false&serverTimezone=Asia/Tokyo";
		String user = "root";
		String password = "nishio240";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);

			System.out.println("MySQL接続成功！");

			conn.close();
		} catch (Exception e) {
			System.out.println("MySQL接続失敗");
			e.printStackTrace();
		}
	}

}
