<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<jsp:include page="/menu.jsp" />

<h3>商品一覧</h3>

件数：${count}件

<c:forEach items="${items}" var="item">
	<div>
		商品番号：${item.code}<br> 商品名：${item.name}<br> 価格：${item.price}円<br>
		個数： <select name="quantity">
			<option value="1">1
			<option value="2">2
			<option value="3">3
			<option value="4">4
			<option value="5">5
		</select> 個<br> <a
			href="${pageContext.request.contextPath}/ShowItemServlet?action=detail&code=${item.code}">
			詳細 </a>
		<button>カートに追加</button>

		<hr>

	</div>
</c:forEach>

<c:choose>

	<c:when test="${action == 'list'}">
		<c:forEach var="i" begin="1" end="${maxPage}">
			<a
				href="${pageContext.request.contextPath}/ShowItemServlet?action=list&code=${code}&page=${i}">
				${i} </a>
		</c:forEach>
	</c:when>

	<c:when test="${action == 'search'}">
		<c:forEach var="i" begin="1" end="${maxPage}">
			<a
				href="${pageContext.request.contextPath}/ShowItemServlet?action=search&keyword=${keyword}&page=${i}">
				${i} </a>
		</c:forEach>
	</c:when>

</c:choose>