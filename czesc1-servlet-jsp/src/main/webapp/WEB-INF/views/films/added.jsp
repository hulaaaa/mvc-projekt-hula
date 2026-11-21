<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Potwierdzenie prezentuje dane zapamiętane w sesji użytkownika. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section class="panel success-panel">
    <div class="success-mark" aria-hidden="true">✓</div>
    <p class="eyebrow">Zapis zakończony</p>
    <h2>Film został dodany</h2>
    <dl class="film-details">
        <div><dt>Tytuł</dt><dd><c:out value="${sessionScope.ostatniTytul}"/></dd></div>
        <div><dt>Reżyser</dt><dd><c:out value="${sessionScope.ostatniRezyser}"/></dd></div>
        <div><dt>Rok</dt><dd><c:out value="${sessionScope.ostatniRok}"/></dd></div>
    </dl>
    <p>W tej sesji dodano: <strong>${sessionScope.liczbaDodanych}</strong>.</p>
    <div class="actions">
        <a class="button" href="${pageContext.request.contextPath}/filmy/add">Dodaj kolejny</a>
        <a class="text-link" href="${pageContext.request.contextPath}/">Wróć na start</a>
    </div>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
