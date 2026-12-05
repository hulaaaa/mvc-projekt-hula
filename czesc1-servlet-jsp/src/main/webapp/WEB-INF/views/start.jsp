<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Repertuar (seanse z repozytorium) jest przekazany przez StartServlet w atrybucie żądania. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Repertuar</h1>
    <table class="data-table">
        <thead>
            <tr><th>Termin</th><th>Film</th><th>Sala</th></tr>
        </thead>
        <tbody>
            <c:forEach items="${requestScope.seanse}" var="seans">
                <tr>
                    <td>${seans.terminTekst}</td>
                    <td><a href="${pageContext.request.contextPath}/filmy/szczegoly?id=${seans.film.id}"><c:out value="${seans.film.tytul}"/></a></td>
                    <td><c:out value="${seans.sala}"/></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/">Wróć na start</a>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
