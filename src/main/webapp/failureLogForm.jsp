<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="model.Memo"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>失敗ログ作成</title>
</head>
<body>
	<h1>失敗ログ作成</h1>

	<%
String memoId = (String) request.getAttribute("memoId");
%>

	<%
Memo memo = (Memo) request.getAttribute("memo");
%>

	<p>
		元メモ：<%=memo.getContent()%></p>

	<form action="failureLog" method="post">
		<p>
			タイトル：<br> <input type="text" name="title">
		</p>

		<p>
			原因：<br>
			<textarea name="cause"></textarea>
		</p>

		<p>
			対策：<br>
			<textarea name="solution"></textarea>
		</p>

		<p>
			カテゴリ：<br> <input type="text" name="category">
		</p>

		<button type="submit">登録</button>

		<input type="hidden" name="memoId" value="<%= memo.getMemoId() %>">
	</form>
</body>
</html>