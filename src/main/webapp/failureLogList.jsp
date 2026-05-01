<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.FailureLog"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>失敗ログ一覧</title>
</head>
<body>

<h1>失敗ログ一覧</h1>

<%
List<FailureLog> logList = (List<FailureLog>) request.getAttribute("logList");
%>

<ul>
<% for (FailureLog log : logList) { %>
    <li>
        <strong><%= log.getTitle() %></strong><br>
        原因：<%= log.getCause() %><br>
        対策：<%= log.getSolution() %><br>
        カテゴリ：<%= log.getCategory() %>
    </li>
<% } %>
</ul>

<a href="memo">メモ一覧に戻る</a>

</body>
</html>