package jdbc.sec04;

import java.util.ArrayList;

// DAO의 메서드 표준 정의
public interface IBookDAO {
	// 1권의 책 정보 등록
	public void insertBook(BookDTO dto);
	
	// 전체 책 정보 조회
	public ArrayList<BookDTO> getAllBook();
	
	// 1권의 책 정보 조회
	public BookDTO detailBook(String bookNo);
	
	// 1권의 책 정보 삭제
	public void deleteBook(String bookNo);
	
	// 1권의 책 정보 수정
	public void updateBook(BookDTO dto);
	
	// 출판사별 책 검색
	public ArrayList<BookDTO> searchBook(String pubName);
}
