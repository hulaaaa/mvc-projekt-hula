<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Repertuar przekazany przez StartServlet jako atrybut żądania. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section class="panel">
    <p class="eyebrow">Dzisiaj w kinie</p>
    <h2>Repertuar</h2>
    <ul class="movie-list">
        <c:forEach items="${requestScope.filmy}" var="film">
            <li><span><c:out value="${film}"/></span><span class="badge">Dostępny</span></li>
        </c:forEach>
    </ul>
    <a class="text-link" href="${pageContext.request.contextPath}/">Wróć na start</a>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
