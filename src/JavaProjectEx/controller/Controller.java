package JavaProjectEx.controller;

import java.util.Vector;

import JavaProjectEx.model.BookDAO;
import JavaProjectEx.model.IBookDAO;
import JavaProjectEx.model.BookDTO;
import JavaProjectEx.view.BookListView;
import JavaProjectEx.view.ResultView;

// View별로 컨트롤러 각각 구성해서 사용하면 DAO 접근 통로가 많아지고 DB 사용 제어가 불가능함
// 따라서 싱글톤으로 구성 : 단 하나만 객체 생성 - 공유해서 사용
public class Controller {
	// 본인 객체 인스턴스를 본인이 제공 - private static으로 객체 구성
	private static Controller instance = new Controller();
	
	private Controller() {
		// new 연산자로 생성자 호출 불가능하게 막음
	}
	
	// 외부호출가능. 클래스명으로 바로 호출 가능
	public static Controller getTinstance() {
		return instance; // 호출되면 공유 instance의 참조값을 반환
	}
	
	///////////// 데이터 처리 메서드 /////////////
	BookDAO dao = new BookDAO(); // BookDAO가 갖고 있는 모든 메서드 사용가능
	IBookDAO iDao = new BookDAO(); // IBookDAO의 메서드만 사용가능
	public void insert(BookDTO newDto) {
		// DAO의 insert() 호출
		try {
			BookDTO dto = new BookDTO();
			dto.setBookName(newDto.getBookName());
			dto.setBookAuthor(newDto.getBookAuthor());
			dto.setBookPrice(newDto.getBookPrice());
			dto.setBookDate(newDto.getBookDate());
			dto.setBookStock(newDto.getBookStock());
			dto.setPubNo(newDto.getPubNo());
			
			//iDao.insert(dto); // 권장
			if (dao.insert(dto)) {
				ResultView.succMsg("도서 정보가 등록되었습니다");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
			ResultView.errorMsg("도서 정보 등록 오류");
		}
	}
	
	public void getAllBook() {
		try {
			// DAO의 getAllBook() 메서드 호출
			Vector<BookDTO> dataSet = dao.getAllBook();
			
			if (dataSet.size() != 0) { // 반환 레코드가 있으면
				BookListView.showAllBook(dataSet);
			} else {
				ResultView.succMsg("검색 결과가 없습니다");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
			ResultView.errorMsg("잠시 후에 재요청 바랍니다");
		}
	}
	
	public void update(BookDTO newDto) {
		// DAO의 update() 호출
		try {
			BookDTO dto = new BookDTO();
			dto.setBookName(newDto.getBookName());
			dto.setBookAuthor(newDto.getBookAuthor());
			dto.setBookPrice(newDto.getBookPrice());
			dto.setBookDate(newDto.getBookDate());
			dto.setBookStock(newDto.getBookStock());
			dto.setPubNo(newDto.getPubNo());
			
			//iDao.insert(dto); // 권장
			if (dao.update(dto)) {
				ResultView.succMsg("도서 정보가 수정되었습니다");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
			ResultView.errorMsg("도서 정보 수정 오류");
		}
	}
	
	public void delete(String bookNo) {
		try {
			BookDTO dto = new BookDTO();
			dto.setBookNo(bookNo);
			
			if (dao.delete(dto)) {
				ResultView.succMsg(bookNo + " 도서를 삭제했습니다");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
			ResultView.errorMsg("도서 정보 삭제 오류");
		}
	}
}
