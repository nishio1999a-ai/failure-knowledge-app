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

    <form action="memo" method="post"><%--入力内容をmemoに送る、つまりMemoServletのdoPost()が動く --%>
        <input type="text" name="content"><%--メモ入力欄 --%>
        <button type="submit">登録</button>
    </form>
</body>
</html>