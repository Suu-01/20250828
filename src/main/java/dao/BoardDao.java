package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.BoardDto;


public class BoardDao {
	private Connection getConnection() throws ClassNotFoundException, SQLException {  // DBMS 접속
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/du0821", "root", "1234");
		return conn;
	}
	
	public List<BoardDto> selectList() {   //tiny 테이블의 모든 자료를 가져옴
		List<BoardDto> list = new ArrayList<>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
		    conn = getConnection();
		    pstmt = conn.prepareStatement("select * from board order by num");
		    rs = pstmt.executeQuery();
		    while (rs.next()) {
		        int num = rs.getInt("num");
		    	String writer = rs.getString("writer");
		    	String title = rs.getString("title");
		    	String content = rs.getString("content");
		    	String regtime = rs.getString("regtime");
		        list.add(new BoardDto(num, writer, title, content, regtime));
		    }
		} catch (SQLException e) {
		    System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
		    System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (rs != null) rs.close();
		        if (pstmt != null) pstmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		        System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
		return list;
	}
	
	public BoardDto selectOne(String num1) { 
		BoardDto dto = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
		    conn = getConnection();
		    pstmt = conn.prepareStatement("SELECT * FROM board where num = ?");
		    pstmt.setString(1, num1);
		    rs = pstmt.executeQuery();
		    while (rs.next()) {
		    	int num = rs.getInt("num");
		    	String writer = rs.getString("writer");
		    	String title = rs.getString("title");
		    	String content = rs.getString("content");
		    	String regtime = rs.getString("regtime");
		        dto = new BoardDto(num, writer, title, content, regtime);
		    }
		} catch (SQLException e) {
		    System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
		    System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (rs != null) rs.close();
		        if (pstmt != null) pstmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		        System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
		return dto;
	}
	
	public void insertOne(BoardDto dto) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = getConnection();
			pstmt = conn.prepareStatement("insert into board(writer, title, content, regtime) values (?,?,?, NOW())");
			pstmt.setString(1, dto.getWriter());
			pstmt.setString(2, dto.getTitle());
			pstmt.setString(3, dto.getContent());
			pstmt.executeUpdate();
		} catch (SQLException e) {
		    System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
		    System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (pstmt != null) pstmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		        System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
	}
	
	public void deleteOne(String num) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = getConnection();
			pstmt = conn.prepareStatement("delete from board where num = ?");
			pstmt.setString(1, num);
			pstmt.executeUpdate();
		} catch (SQLException e) {
		    System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
		    System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (pstmt != null) pstmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		        System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
	}
	
	public void updateOne(BoardDto dto) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = getConnection();
			pstmt = conn.prepareStatement("update board set title=?,content=?,regtime=now() where num = ?");
			pstmt.setString(1, dto.getTitle());
			pstmt.setString(2, dto.getContent());
			pstmt.setInt(3, dto.getNum());
			pstmt.executeUpdate();
		} catch (SQLException e) {
		    System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
		    System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (pstmt != null) pstmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		        System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
	}
}
