<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Lista filmów przekazana przez FilmController w atrybucie żądania "filmy". --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Filmy</h1>
    <c:if test="${not empty sessionScope.komunikat}">
        <p class="success" role="status"><c:out value="${sessionScope.komunikat}"/></p>
        <c:remove var="komunikat" scope="session"/>
    </c:if>
    <form class="filter-form" method="get" action="<c:url value='/filmy'/>">
        <label for="q">Szukaj po tytule lub reżyserze</label>
        <input id="q" name="q" value="<c:out value='${q}'/>" placeholder="np. Nolan">
        <label for="gatunek">Gatunek</label>
        <select id="gatunek" name="gatunek">
            <option value="">Wszystkie gatunki</option>
            <c:forEach items="${gatunki}" var="g">
                <option value="<c:out value='${g}'/>" <c:if test="${wybranyGatunek == g}">selected</c:if>>
                    <c:out value="${g}"/>
                </option>
            </c:forEach>
        </select>
        <button type="submit">Szukaj</button>
        <c:url var="allFilmsUrl" value="/filmy"/>
        <a href="${allFilmsUrl}">Wyczyść</a>
    </form>
    <c:choose>
        <c:when test="${empty filmy}">
            <p>Nie znaleziono filmów spełniających kryteria.</p>
        </c:when>
        <c:otherwise>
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
                    <td>
                        <c:url var="detailsUrl" value="/filmy/szczegoly"><c:param name="id" value="${film.id}"/></c:url>
                        <c:url var="editUrl" value="/filmy/edit"><c:param name="id" value="${film.id}"/></c:url>
                        <c:url var="deleteUrl" value="/filmy/delete"/>
                        <a href="${detailsUrl}">Szczegóły</a>
                        <a href="${editUrl}">Edytuj</a>
                        <form class="inline-form" method="post" action="${deleteUrl}">
                            <input type="hidden" name="id" value="<c:out value='${film.id}'/>">
                            <button type="submit">Usuń</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
        </c:otherwise>
    </c:choose>
    <c:url var="addUrl" value="/filmy/add"/>
    <p class="actions"><a href="${addUrl}">Dodaj film</a></p>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
