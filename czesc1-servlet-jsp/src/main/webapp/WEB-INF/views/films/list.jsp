<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Lista filmów przekazana przez FilmController w atrybucie żądania "filmy". --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Filmy</h1>
    <table class="data-table">
        <thead>
            <tr><th>Tytuł</th><th>Reżyser</th><th>Rok</th><th>Gatunek</th><th></th></tr>
        </thead>
        <tbody>
            <c:forEach items="${filmy}" var="film">
                <tr>
                    <td><c:out value="${film.tytul}"/></td>
                    <td><c:out value="${film.rezyser}"/></td>
                    <td>${film.rok}</td>
                    <td><c:out value="${film.gatunek}"/></td>
                    <td><a href="${pageContext.request.contextPath}/filmy/szczegoly?id=${film.id}">Szczegóły</a></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <p class="actions"><a href="${pageContext.request.contextPath}/filmy/add">Dodaj film</a></p>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
