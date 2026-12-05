<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Szczegóły filmu i jego seanse (relacja 1:N) z atrybutów "film" i "seanse". --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1><c:out value="${film.tytul}"/></h1>
    <dl class="details">
        <dt>Reżyser</dt><dd><c:out value="${film.rezyser}"/></dd>
        <dt>Rok produkcji</dt><dd>${film.rok}</dd>
        <dt>Gatunek</dt><dd><c:out value="${film.gatunek}"/></dd>
    </dl>

    <h2>Seanse</h2>
    <c:if test="${empty seanse}">
        <p>Ten film nie ma jeszcze zaplanowanych seansów.</p>
    </c:if>
    <c:if test="${not empty seanse}">
        <table class="data-table">
            <thead>
                <tr><th>Termin</th><th>Sala</th><th>Liczba miejsc</th></tr>
            </thead>
            <tbody>
                <c:forEach items="${seanse}" var="seans">
                    <tr>
                        <td>${seans.terminTekst}</td>
                        <td><c:out value="${seans.sala}"/></td>
                        <td>${seans.liczbaMiejsc}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <p class="actions"><a href="${pageContext.request.contextPath}/filmy">Powrót do listy</a></p>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
