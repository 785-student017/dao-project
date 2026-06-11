<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<a href="${pageContext.request.contextPath}/ShowItemServlet?action=top">
	トップ </a>
|

<c:forEach items="${categories}" var="category">
	<a
		href="${pageContext.request.contextPath}/ShowItemServlet?action=list&code=${category.code}">
		${category.name} </a> |
</c:forEach>

<a href="${pageContext.request.contextPath}/CartServlet?action=show">
	カート </a>

<form action="${pageContext.request.contextPath}/ShowItemServlet"
	method="get" style="display: inline;">
	<input type="hidden" name="action" value="search"> <input
		type="text" name="keyword">
	<button type="submit">検索</button>
</form>