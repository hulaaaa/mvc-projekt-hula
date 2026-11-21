<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Repertuar jest przekazany przez StartServlet w atrybucie żądania. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Repertuar na dziś</h1>
    <ul class="movie-list">
        <c:forEach items="${requestScope.filmy}" var="film">
            <li><c:out value="${film}"/></li>
        </c:forEach>
    </ul>
    <a href="${pageContext.request.contextPath}/">Wróć na start</a>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
