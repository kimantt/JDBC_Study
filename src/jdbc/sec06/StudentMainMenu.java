package jdbc.sec06;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMainMenu {

	public static void main(String[] args) {
		// 필요 객체 생성 및 변수 선언
		StudentDAO dao = new StudentDAO(); // 객체 생성 시 자동으로 DB 연결
		Scanner sc = new Scanner(System.in);
		ArrayList<StudentDTO> stdList = null;
		String stdNo;
		String dptName;
		
		
		loop : while (true) {
			try {
				System.out.println("※※학생 정보 조회 프로그램※※");
				System.out.println("1. 학생 정보 입력");
				System.out.println("2. 전체 학생 정보 조회");
				System.out.println("3. 특정 학생 정보 조회");
				System.out.println("4. 학생 정보 삭제");
				System.out.println("5. 학생 정보 수정");
				System.out.println("6. 특정 과의 학생 정보 조회");
				System.out.println("7. 프로그램 종료");
				System.out.println("----------------------");
				System.out.print("메뉴 번호 입력 : ");
				
				switch (sc.nextInt()) {
				case 1:
					// 1. 학생 정보 입력
					// DAO 클래스의 insertStudent(StudentDTO) 호출
					sc.nextLine();
					dao.insertStudent(ReadWrite.getStdInfo(sc));
					break;
				case 2:
					// 2. 전체 학생 정보 조회
					// DAO 클래스의 getAllstudent() 호출
					sc.nextLine();
					stdList = dao.getAllStudent();
					ReadWrite.writeStdInfo(stdList);
					break;
				case 3:
					// 3. 특정 학생 정보 조회
					// DAO 클래스의 detailStudent() 호출
					sc.nextLine();
					System.out.println("학번을 입력하세요");
					stdNo = sc.nextLine();
					ReadWrite.writeStdInfo(dao.detailStudent(stdNo));
					break;
				case 4:
					// 4. 학생 정보 삭제
					sc.nextLine();
					System.out.println("학번을 입력하세요");
					stdNo = sc.nextLine();
					dao.deleteStudent(stdNo);
					break;
				case 5:
					// 5. 학생 정보 수정 (수정하려고 하는 학생의 개별정보를 출력)
					sc.nextLine();
					System.out.println("학번을 입력하세요");
					stdNo = sc.nextLine();
					ReadWrite.writeStdInfo(dao.detailStudent(stdNo));
					break;
				case 6:
					// 6. 학과명을 통한 검색
					sc.nextLine();
					System.out.println("학과명를 입력하세요");
					dptName = sc.nextLine();
					ReadWrite.writeStdInfo(dao.searchStudent(dptName));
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
