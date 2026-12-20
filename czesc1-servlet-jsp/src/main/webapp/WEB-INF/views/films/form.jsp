<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Formularz korzysta z param, listy gatunków i mapy błędów przekazanych przez FilmController. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <c:choose>
        <c:when test="${empty film}"><h1>Dodaj film</h1></c:when>
        <c:otherwise><h1>Edytuj film</h1></c:otherwise>
    </c:choose>
    <p>Wszystkie pola są wymagane.</p>

    <c:if test="${not empty bledy}">
        <p class="error-summary" role="alert">Formularz zawiera ${bledy.size()} ${bledy.size() == 1 ? 'błąd' : 'błędy'}.</p>
    </c:if>

    <c:url var="formUrl" value="${empty film ? '/filmy/add' : '/filmy/edit'}"/>
    <form method="post" action="${formUrl}" novalidate>
        <c:if test="${not empty film}">
            <input type="hidden" name="id" value="<c:out value='${film.id}'/>">
        </c:if>
        <label for="tytul">Tytuł</label>
        <input id="tytul" name="tytul" value="<c:out value='${empty formTytul ? film.tytul : formTytul}'/>" aria-describedby="tytul-error">
        <span id="tytul-error" class="error"><c:out value="${bledy.tytul}"/></span>

        <label for="rezyser">Reżyser</label>
        <input id="rezyser" name="rezyser" value="<c:out value='${empty formRezyser ? film.rezyser : formRezyser}'/>" aria-describedby="rezyser-error">
        <span id="rezyser-error" class="error"><c:out value="${bledy.rezyser}"/></span>

        <label for="rok">Rok produkcji</label>
        <input id="rok" name="rok" inputmode="numeric" value="<c:out value='${empty formRok ? film.rok : formRok}'/>" aria-describedby="rok-error">
        <span id="rok-error" class="error"><c:out value="${bledy.rok}"/></span>

        <label for="gatunek">Gatunek</label>
        <select id="gatunek" name="gatunek" aria-describedby="gatunek-error">
            <option value="">-- wybierz --</option>
            <c:forEach items="${gatunki}" var="g">
                <option value="<c:out value='${g}'/>" <c:if test="${(empty formGatunek ? film.gatunek : formGatunek) == g}">selected</c:if>><c:out value="${g}"/></option>
            </c:forEach>
        </select>
        <span id="gatunek-error" class="error"><c:out value="${bledy.gatunek}"/></span>

        <p class="actions">
            <button type="submit">Zapisz film</button>
            <a href="${pageContext.request.contextPath}/filmy">Anuluj</a>
        </p>
    </form>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
