<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Potwierdzenie prezentuje dane zapisane w sesji. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Film został dodany</h1>
    <p>Ostatnio dodany film: <strong><c:out value="${sessionScope.ostatniTytul}"/></strong>.</p>
    <p>W tej sesji dodano: <strong>${sessionScope.liczbaDodanych}</strong>.</p>
    <p class="actions">
        <a href="${pageContext.request.contextPath}/filmy/add">Dodaj kolejny film</a>
        <a href="${pageContext.request.contextPath}/">Wróć na start</a>
    </p>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
