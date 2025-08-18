package JavaProjectEx.view;

import java.util.Scanner;

public class MainView {

	public static void main(String[] args) {
		// 메뉴 구성
		Scanner sc = new Scanner(System.in); // System.in은 Scanner 객체들끼리 공유해서 사용하는 stream
		int menuNum;
		
		wrap : while (true) { // 옳바른 입력과 기능 실행 후 다시 메뉴를 보여줌
			System.out.println("===============도서관리 프로그램=============");
			System.out.println("1. 도서정보 등록");
			System.out.println("2. 도서정보 조회");
			System.out.println("3. 도서정보 수정");
			System.out.println("4. 도서정보 삭제");
			System.out.println("5. 종료");
			System.out.println("========================================");
			
			loop : while (true) { // 잘못된 입력 시 메뉴를 다시 보여주지 않음
				try {
					System.out.print("메뉴 번호 입력 : ");
					menuNum = sc.nextInt();
					sc.nextLine(); // 입력버퍼 비우기
					
					switch (menuNum) {
					case 1:
						BookInsertView bis = new BookInsertView();
						bis.insert();
						break loop;
					case 2:
						BookListView bls = new BookListView();
						bls.getAllBook();
						break loop;
					case 3:
						BookUpdateView bus = new BookUpdateView();
						bus.updateBook();
						break loop;
					case 4:
						BookDeleteView bdv = new BookDeleteView();
						bdv.delete();
						break loop;
					case 5: 
						System.out.println("-------------------------");
						System.out.println("종료합니다");
						System.out.println("-------------------------");
						break wrap;
					default:
						System.out.println("잘못 입력하였습니다.");
						break;
					}
					
				} catch(Exception e) {
					System.out.println("잘못 입력하였습니다.");
					sc.nextLine(); // 입력버퍼 비우기
				}

			}
			
		}
		
		sc.close();

	}

}
