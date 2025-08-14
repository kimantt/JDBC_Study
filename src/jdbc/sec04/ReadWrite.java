package jdbc.sec04;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

// 입출력 기능
public class ReadWrite {
	
	// 책 정보 입력 (insert / update 사용)
	public static BookDTO getBookInfo(Scanner sc) {
		BookDTO dto = null;
		try {
			// 책 정보 입력
			System.out.println("책 정보 등록");
			System.out.print("책 번호 입력 : ");
			String bookNo = sc.nextLine();
			
			System.out.print("책 제목 입력 : ");
			String bookName = sc.nextLine();
			
			System.out.print("책 가격 입력 : ");
			int bookPrice = sc.nextInt();
			sc.nextLine();
			
			System.out.print("출판 날짜 입력 : ");
			String bookDate = sc.nextLine();
			// 입력한 문자열을 Date타입으로 변환
			SimpleDateFormat fm = new SimpleDateFormat("YYYY-MM-DD");
			Date date = fm.parse(bookDate);
			
			System.out.print("출판사 번호 입력 : ");
			String pubNo = sc.nextLine();
			
			dto = new BookDTO(bookNo, bookName, bookPrice, date, pubNo);
			
		} catch(Exception e) {
			System.out.println("입력 오류");
			e.printStackTrace();
		}
		
		return dto;
	}
	
	// 출력 메서드
	public static void writeBookInfo(ArrayList<BookDTO> bookList) {
		System.out.println("----- 전체 책 정보 조회 ------");
		System.out.format("%-10s\t %-10s\t %-4s\t %13s\t %5s\n", 
				"번호", "제목", "가격", "출판일", "출판사번호");	
		
		for(BookDTO dto : bookList) {
			String bookNo = dto.getBookNo();
			String bookName = dto.getBookName();
			int bookPrice = dto.getBookPrice();
			Date bookDate = dto.getBookDate();
			String pubNo = dto.getPubNo();
			
			System.out.format("%-10s\t %-10s\t %-4s\t %13s\t %5s\n", 
					bookNo, bookName, bookPrice, bookDate, pubNo);
		}
	}
	
	// 책 1권 정보 출력 메서드
	public static void writeBookInfo(BookDTO dto) {
		System.out.println("----- 책 정보 조회 ------");
		System.out.format("%-10s\t %-10s\t %-4s\t %13s\t %5s\n", 
				"번호", "제목", "가격", "출판일", "출판사번호");		
		
		String bookNo = dto.getBookNo();
		String bookName = dto.getBookName();
		int bookPrice = dto.getBookPrice();
		Date bookDate = dto.getBookDate();
		String pubNo = dto.getPubNo();
		
		System.out.format("%-10s\t %-10s\t %-4s\t %13s\t %5s\n", 
				bookNo, bookName, bookPrice, bookDate, pubNo);
	}

}
