package jdbc.sec04;

import java.util.ArrayList;
import java.util.Scanner;

public class BookMainMenu {

	public static void main(String[] args) {
		// 필요 객체 생성 및 변수 선언
		BookDAO dao = new BookDAO();
		Scanner sc = new Scanner(System.in);
		ArrayList<BookDTO> bookList = null;
		String bookNo;
		String pubName;
		
		loop : while (true) {
			try {
				System.out.println("※※책 정보 조회 프로그램※※");
				System.out.println("1. 책 정보 입력");
				System.out.println("2. 전체 책 정보 조회");
				System.out.println("3. 특정 책 정보 조회");
				System.out.println("4. 책 정보 삭제");
				System.out.println("5. 책 정보 수정");
				System.out.println("6. 특정 출판사의 책 정보 조회");
				System.out.println("7. 프로그램 종료");
				System.out.println("-----------------------");
				System.out.print("메뉴 번호 입력 : ");
				
				switch (sc.nextInt()) {
				case 1:
					// 1. 책 정보 입력
					sc.nextLine();
					dao.insertBook(ReadWrite.getBookInfo(sc));
					break;
				case 2:
					// 2. 전체 책 정보 조회
					sc.nextLine();
					bookList = dao.getAllBook();
					ReadWrite.writeBookInfo(bookList);
					break;
				case 3:
					// 3. 특정 책 정보 조회
					sc.nextLine();
					System.out.println("책 번호를 입력하세요");
					bookNo = sc.nextLine();
					ReadWrite.writeBookInfo(dao.detailBook(bookNo));
					break;
				case 4:
					// 4. 책 정보 삭제
					sc.nextLine();
					System.out.println("책 번호를 입력하세요");
					bookNo = sc.nextLine();
					dao.deleteBook(bookNo);
					break;
				case 5:
					// 5. 책 정보 수정
					sc.nextLine();
					System.out.println("책 번호를 입력하세요");
					bookNo = sc.nextLine();
					dao.updateBook(ReadWrite.getBookInfo(sc));
					break;
				case 6:
					// 6. 출판사 이름을 통한 검색
					sc.nextLine();
					System.out.println("출판사 이름을 입력하세요");
					pubName = sc.nextLine();
					ReadWrite.writeBookInfo(dao.searchBook(pubName));
					break;
				case 7:
					// 7. 프로그램 종료
					System.out.println("종료합니다");
					DBConnect.close(dao.getCon());
					break loop;
				default:
					sc.nextLine();
					System.out.println("1 ~ 7 사이의 정수만 입력해주세요.");
					break;
				}
				
			} catch(Exception e) {
				sc.nextLine();
				System.out.println("오류 발생");
				e.printStackTrace();
			}
		}
		
		sc.close();

	}

}
