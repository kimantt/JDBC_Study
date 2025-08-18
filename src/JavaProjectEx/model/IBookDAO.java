package JavaProjectEx.model;

import java.util.Vector;

public interface IBookDAO {
	public Vector<BookDTO> getAllBook() throws Exception; // 전체 도서 정보 조회
	public boolean insert(BookDTO dto) throws Exception;
	public boolean update(BookDTO dto) throws Exception;
	public boolean delete(BookDTO dto) throws Exception;
}
