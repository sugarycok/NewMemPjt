package com.office.ex;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MemberService {

	public int signupConfirm(HttpServletRequest request, HttpServletResponse response) {

		String memId = request.getParameter("memId");		//gildong
		String memPw = request.getParameter("memPw");		//1234
		String memMail = request.getParameter("memMail");	//gildong@gmail.com
		
		System.out.println("memId: "+memId);
		System.out.println("memPw: "+memPw);		
		System.out.println("memMail: "+memMail);	
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memId, memPw, memMail);
		
		if(result > 0) {
			System.out.println("SIGNUP SUCCESS!!");
		}else {
			System.out.println("SIGNUP FAIL!!");

		}
		
		return result;
		
	}

	public int signinConfirm(HttpServletRequest request, HttpServletResponse response) {
		
		String memId = request.getParameter("memId");		//gildong
		String memPw = request.getParameter("memPw");		//1234
		
		System.out.println("memId: "+memId);
		System.out.println("memPw: "+memPw);		

		MemberDao memberDao = new MemberDao();
		int result = memberDao.selectMember(memId, memPw);

		if(result > 0) {
			System.out.println("SIGNIN SUCCESS!!");
		}else {
			System.out.println("SIGNIN FAIL!!");

		}
		
		return result;
	}

}
