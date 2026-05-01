<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>メモ登録</title>
</head>
<body>
	<h1>メモ登録</h1>
	<%
	if ("true".equals(request.getParameter("success"))) {
	%>
	<p>メモを登録しました。</p>
	<%
	}
	%>
	<%@ page import="java.util.List, model.Memo"%>

	<%
List<Memo> memoList = (List<Memo>) request.getAttribute("memoList");
%>

	<%
Integer editId = (Integer) request.getAttribute("editId");
%>

	<ul>
		<% for (Memo m : memoList) { %>
		<li>
			<% if (editId != null && editId == m.getMemoId()) { %> <!-- 編集モード -->
			<form action="memo" method="post" style="display: inline;">
				<input type="hidden" name="memoId" value="<%= m.getMemoId() %>">
				<input type="text" name="content" value="<%= m.getContent() %>">
				<button type="submit" name="action" value="update">更新</button>
			</form> <% } else { %> <!-- 通常表示 --> <%= m.getContent() %>

			<form action="memo" method="post" style="display: inline;">
				<input type="hidden" name="memoId" value="<%= m.getMemoId() %>">
				<button type="submit" name="action" value="delete">削除</button>
			</form>

			<form action="memo" method="get" style="display: inline;">
				<input type="hidden" name="memoId" value="<%= m.getMemoId() %>">
				<button type="submit" name="action" value="edit">編集</button>
			</form>

			<form action="failureLog" method="get" style="display: inline;">
				<input type="hidden" name="memoId" value="<%= m.getMemoId() %>">
				<button type="submit" name="action" value="create">失敗ログ化</button>
			</form> <% } %>

		</li>
		<% } %>
	</ul>

	<form action="memo" method="post">
		<%--入力内容をmemoに送る、つまりMemoServletのdoPost()が動く --%>
		<input type="text" name="content">
		<%--メモ入力欄 --%>
		<button type="submit">登録</button>
	</form>
</body>
</html>