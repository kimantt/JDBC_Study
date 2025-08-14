package jdbc.sec04;

import java.sql.Connection;
import java.sql.DriverManager;

public class PrdDBConn {
	
	public Connection getConnection() {
		Connection con = null;
		
		try {
			String url = "jdbc:oracle:thin:@localhost:1521:xe";
			String user = "C##SQL_USER";
			String pwd = "1234";
			
			con = DriverManager.getConnection(url, user, pwd);
			
			if (con != null)
				System.out.println("DB 연결 성공");
			else
				System.out.println("DB 연결 실패");
			
			
		} catch(Exception e) {
			System.out.println("오류 발생");
			e.printStackTrace();
		}
		
		return con;
	}
}
