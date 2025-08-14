package jdbc.sec05;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteMain {

	public static void main(String[] args) {
		// where절 이용해서 특정 튜플만 삭제되도록 질의 구성
		DBConnect dbCon = new DBConnect();
		Connection con = null;
		PreparedStatement pstmt = null;
		Scanner sc = new Scanner(System.in);
		
		String bookNo;
		System.out.println("도서정보 삭제");
		System.out.print("삭제할 도서번호 입력 : ");
		bookNo = sc.nextLine();
		
		try {
			con = dbCon.getConnection();
			
			String sql = "delete book where bookNo = ?";
			
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, bookNo);
			
			pstmt.executeUpdate();
			
			System.out.println("도서정보 삭제 성공");
			
		} catch(SQLException e) {
			System.out.println("도서정보 삭제 실패");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(con, pstmt);
		}
		
		sc.close();

	}

}
