package jdbc.sec04;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProductMain {

	public static void main(String[] args) {
		// product 테이블의 데이터를 가져와서 출력
		
		PrdDBConn dbCon = new PrdDBConn();
		Connection con = dbCon.getConnection();
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			stmt = con.createStatement();
			
			String sql = "select * from product";
			rs = stmt.executeQuery(sql);
			
			System.out.println("상품번호\t 상품명\t 가격\t 제조사\t 색상\t 카테고리");
			while (rs.next()) {
				String prdNo = rs.getString(1);
				String prdName = rs.getString(2);
				int prdPrice = rs.getInt(3);
				String prdMaker = rs.getString(4);
				String prdColor = rs.getString(5);
				int ctgNo = rs.getInt(6);
				
				System.out.format("%s\t %s\t %d\t %s\t %s\t %d\n", 
								   prdNo, prdName, prdPrice, prdMaker, prdColor, ctgNo);
			}
			rs.close();
			stmt.close();
			con.close();
			
			
		} catch(SQLException e) {
			System.out.println("오류 발생");
			e.printStackTrace();
		}

	}

}
