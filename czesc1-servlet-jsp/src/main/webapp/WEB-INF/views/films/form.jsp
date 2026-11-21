<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- Formularz dodawania filmu: param zachowuje wartości, a bledy pochodzą z requestScope. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section class="panel form-panel">
    <p class="eyebrow">Baza kina</p>
    <h2>Dodaj film</h2>
    <p class="lead">Uzupełnij wszystkie pola. Rok produkcji powinien mieścić się w prawidłowym zakresie.</p>

    <c:if test="${not empty bledy}">
        <div class="error-summary" role="alert">
            <strong>Popraw dane w formularzu</strong>
            <span>Znaleziono ${bledy.size()} ${bledy.size() == 1 ? 'błąd' : 'błędy'}.</span>
        </div>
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

        <div class="actions">
            <button type="submit">Zapisz film</button>
            <a class="text-link" href="${pageContext.request.contextPath}/">Anuluj</a>
        </div>
    </form>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
