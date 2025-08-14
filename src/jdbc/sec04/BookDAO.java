package jdbc.sec04;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

// CRUD 기능 구현 클래스
public class BookDAO implements IBookDAO {
	Connection con = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	BookDTO book = null;
	ArrayList<BookDTO> bookList = null;
	
	public BookDAO() {
		con = DBConnect.getConnection();
	}

	public Connection getCon() {
		return con;
	}

	@Override
	public void insertBook(BookDTO dto) {
		// 1권의 책 정보 등록
		try {
			String sql = "insert into book values(?,?,?,?,?)";
			pstmt = con.prepareStatement(sql);
			
			pstmt.setString(1, dto.getBookNo());
			pstmt.setString(2, dto.getBookName());
			pstmt.setInt(3, dto.getBookPrice());
			pstmt.setDate(4, new java.sql.Date(dto.getBookDate().getTime()));
			pstmt.setString(5, dto.getPubNo());
			
			pstmt.executeUpdate();
			
			System.out.println("책 등록 성공");
			
		} catch(SQLException e) {
			System.out.println("책 등록 실패");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(pstmt);
		}
		
	}

	@Override
	public ArrayList<BookDTO> getAllBook() {
		// 전체 책 정보 조회
		bookList = new ArrayList<BookDTO>();
		try {
			String sql = "select * from book order by bookNo";
			pstmt = con.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				String bookNo = rs.getString(1);
				String bookName = rs.getString(2);
				int bookPrice = rs.getInt(3);
				Date bookDate = rs.getDate(4);
				String pubNo = rs.getString(5);
				
				book = new BookDTO(bookNo, bookName, bookPrice, bookDate, pubNo);
				bookList.add(book);
			}
			
		} catch(SQLException e) {
			System.out.println("전체 책 정보 조회 : 오류 발생");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(pstmt, rs);
		}
		return bookList;
	}

	@Override
	public BookDTO detailBook(String bookNo) {
		// 1권의 책 정보 조회
		try {
			String sql = "select * from book where bookNo = ?";
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, bookNo);
			rs = pstmt.executeQuery();
			
			rs.next();
			bookNo = rs.getString(1);
			String bookName = rs.getString(2);
			int bookPrice = rs.getInt(3);
			Date bookDate = rs.getDate(4);
			String pubNo = rs.getString(5);
			
			book = new BookDTO(bookNo, bookName, bookPrice, bookDate, pubNo);
			
		} catch(SQLException e) {
			System.out.println("1권의 책 정보 조회 : 오류 발생");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(pstmt, rs);
		}
		return book;
	}

	@Override
	public void deleteBook(String bookNo) {
		// 1권의 책 정보 삭제
		try {
			String sql = "delete from book where bookNo = ?";
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, bookNo);
			
			pstmt.executeUpdate();
			
			System.out.println("책 정보 삭제 성공");
			
		} catch(SQLException e) {
			System.out.println("책 정보 삭제 실패");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(pstmt);
		}
		
	}

	@Override
	public void updateBook(BookDTO dto) {
		// 1권의 책 정보 수정
		try {
			String sql = "update book set bookName = ?, bookPrice = ?,"
					+ "bookDate = ?, pubNo = ? where bookNo = ?";
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, dto.getBookName());
			pstmt.setInt(2, dto.getBookPrice());
			pstmt.setDate(3, new java.sql.Date(dto.getBookDate().getTime()));
			pstmt.setString(4, dto.getPubNo());
			pstmt.setString(5, dto.getBookNo());
			
			pstmt.executeUpdate();
			
			System.out.println("정보 수정 성공");
			
		} catch(SQLException e) {
			System.out.println("정보 수정 실패, 오류발생");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(pstmt);
		}
		
	}

	@Override
	public ArrayList<BookDTO> searchBook(String pubName) {
		// 출판사별 책 검색
		bookList = new ArrayList<BookDTO>();
		try {
			String sql = "select * from book, publisher where book.pubNo = publisher.pubNo and publisher.pubName = ?";
			
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, pubName);
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				String bookNo = rs.getString(1);
				String bookName = rs.getString(2);
				int bookPrice = rs.getInt(3);
				Date bookDate = rs.getDate(4);
				String pubNo = rs.getString(5);
				
				book = new BookDTO(bookNo, bookName, bookPrice, bookDate, pubNo);
				
				bookList.add(book);
			}
			
		} catch(SQLException e) {
			System.out.println("출판사별 책 검색 : 오류 발생");
			e.printStackTrace();
			
		} finally {
			DBConnect.close(pstmt, rs);
		}
		return bookList;
	}
}
