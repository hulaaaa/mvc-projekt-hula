<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Strona startowa aplikacji wykorzystująca obiekty EL header i pageContext. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<section class="hero">
    <p class="eyebrow">Projekt Servlet + JSP</p>
    <h2>Kino – część I</h2>
    <p>Dodawaj filmy, sprawdzaj repertuar i obserwuj działanie aplikacji webowej.</p>
    <a class="button" href="${pageContext.request.contextPath}/filmy/add">Dodaj film</a>
</section>

<section class="card-grid" aria-label="Funkcje aplikacji">
    <a class="card" href="${pageContext.request.contextPath}/start">
        <strong>Repertuar</strong><span>Dzisiejsze propozycje filmowe</span>
    </a>
    <a class="card" href="${pageContext.request.contextPath}/info?rezyser=Machulski&amp;rok=1983">
        <strong>Informacje o żądaniu</strong><span>Parametry i dane HTTP</span>
    </a>
    <a class="card" href="${pageContext.request.contextPath}/lifecycle">
        <strong>Cykl życia servletu</strong><span>Licznik obsłużonych żądań</span>
    </a>
</section>

<section class="panel">
    <h2>Wybierz film</h2>
    <form action="${pageContext.request.contextPath}/start" method="post">
        <label>Imię
            <input type="text" name="imie" placeholder="Np. Dmytro">
        </label>
        <label>Film
            <select name="film">
                <option>Diuna: Część druga</option>
                <option>Oppenheimer</option>
                <option>Seksmisja</option>
            </select>
        </label>
        <button type="submit">Potwierdź wybór</button>
    </form>
    <p class="technical">Przeglądarka: ${header['User-Agent']}</p>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
