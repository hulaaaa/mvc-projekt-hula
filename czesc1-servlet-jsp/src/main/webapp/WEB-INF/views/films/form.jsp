<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Formularz korzysta z param oraz mapy błędów przekazanej przez servlet. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section>
    <h1>Dodaj film</h1>
    <p>Wszystkie pola są wymagane.</p>

    <c:if test="${not empty bledy}">
        <p class="error-summary" role="alert">Formularz zawiera ${bledy.size()} ${bledy.size() == 1 ? 'błąd' : 'błędy'}.</p>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/filmy/add" novalidate>
        <label for="tytul">Tytuł</label>
        <input id="tytul" name="tytul" value="<c:out value='${param.tytul}'/>" aria-describedby="tytul-error">
        <span id="tytul-error" class="error">${bledy.tytul}</span>

        <label for="rezyser">Reżyser</label>
        <input id="rezyser" name="rezyser" value="<c:out value='${param.rezyser}'/>" aria-describedby="rezyser-error">
        <span id="rezyser-error" class="error">${bledy.rezyser}</span>

        <label for="rok">Rok produkcji</label>
        <input id="rok" name="rok" inputmode="numeric" value="<c:out value='${param.rok}'/>" aria-describedby="rok-error">
        <span id="rok-error" class="error">${bledy.rok}</span>

        <p class="actions">
            <button type="submit">Zapisz film</button>
            <a href="${pageContext.request.contextPath}/">Anuluj</a>
        </p>
    </form>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
