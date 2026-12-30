package com.office.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;

public class MemberDao {

	final private String DRIVER = "com.mysql.cj.jdbc.Driver";
	final private String URL = "jdbc:mysql://192.168.56.101:3306/db_member";
	final private String USERNAME = "root";
	final private String PASSWORD = "1234";

	public int insertNewMember(String memId, String memPw, String memMail) {

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {
			// 1. 드라이버 로딩 in 메로리
			Class.forName(DRIVER);

			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. query문 작성(작업지시서)
			String sql = "insert into tbl_member(memId, memPw, memMail) values(?, ?, ?)";

			// 4. PreparedStatement
			pstmt = conn.prepareStatement(sql);

			// 5. set data
			pstmt.setString(1, memId);
			pstmt.setString(2, memPw);
			pstmt.setString(3, memMail);

			// 6. run(작업지시)
			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {

				// 7. 외부 자원 해제
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();

			} catch (Exception e2) {
				e2.printStackTrace();

			}

		}

		return result;

	}

	public int selectMember(String memId, String memPw) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet resultSet = null;
		int result = 0;

		try {

			// 1. 드라이버 로딩
			Class.forName(DRIVER);

			// 2. Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. query문 작성(작업지시서)
			String sql = "select * from tbl_member WHERE memId = ? AND memPw = ?";

			// 4. PreparedStatement
			pstmt = conn.prepareStatement(sql);

			// 5. set data
			pstmt.setString(1, memId);
			pstmt.setString(2, memPw);

			// 6. run(작업지시)
			resultSet = pstmt.executeQuery();

			// 7. 조회 결과 확인
			if (resultSet.next() == true) {

				result = 1;

			}

		} catch (Exception e) {
			e.printStackTrace();
			
		}finally {
			
			try {
				
				// 8. 외부 자원 해제
				if(resultSet != null) resultSet.close();
				if(pstmt != null)pstmt.close();
				if(conn != null) conn.close();

				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;

	}

}
