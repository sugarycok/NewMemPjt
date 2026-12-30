<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="/NewMemPjt/signup_confirm.mem" method="post">
	
	<input type="text" name="memId" placeholder="Input new member ID!!"><br>
	<input type="password" name="memPw" placeholder="Input new member PW!!"><br>
	<input type="email" name="memMail" placeholder="Input new member MAIL!!"><br>
	<input type="submit" value="SIGNUP">
	<input type="reset" value="RESET">	
	
	</form>

</body>
</html>