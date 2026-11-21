<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Wynik formularza strony startowej jest wyświetlany przez JSP. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Cześć, <c:out value="${requestScope.imie}"/>!</h1>
    <c:if test="${not empty requestScope.wybranyFilm}">
        <p>Wybrany film: <strong><c:out value="${requestScope.wybranyFilm}"/></strong>.</p>
    </c:if>
    <a href="${pageContext.request.contextPath}/">Wróć na start</a>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
