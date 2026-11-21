<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Wynik formularza strony startowej prezentowany bez generowania HTML w servlecie. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section class="panel">
    <p class="eyebrow">Twój wybór</p>
    <h2>Cześć, <c:out value="${requestScope.imie}"/>!</h2>
    <c:if test="${not empty requestScope.wybranyFilm}">
        <p class="lead">Wybrany film: <strong><c:out value="${requestScope.wybranyFilm}"/></strong></p>
    </c:if>
    <a class="button" href="${pageContext.request.contextPath}/">Wróć na start</a>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
