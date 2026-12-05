<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Strona startowa wykorzystuje obiekty EL header i pageContext. --%>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h1>Kino – część I</h1>
<p>Prosta aplikacja do obsługi repertuaru kina.</p>

<ul class="page-links">
    <li><a href="${pageContext.request.contextPath}/start">Zobacz repertuar</a></li>
    <li><a href="${pageContext.request.contextPath}/filmy">Lista filmów</a></li>
    <li><a href="${pageContext.request.contextPath}/filmy/add">Dodaj film</a></li>
    <li><a href="${pageContext.request.contextPath}/info?rezyser=Machulski&amp;rok=1983">Informacje o żądaniu</a></li>
    <li><a href="${pageContext.request.contextPath}/lifecycle">Cykl życia servletu</a></li>
</ul>

<section>
    <h2>Wybór filmu</h2>
    <form action="${pageContext.request.contextPath}/start" method="post">
        <label>Imię
            <input type="text" name="imie">
        </label>
        <label>Film
            <select name="film">
                <option>Diuna: Część druga</option>
                <option>Oppenheimer</option>
                <option>Seksmisja</option>
            </select>
        </label>
        <button type="submit">Wyślij</button>
    </form>
    <p class="small-text">Przeglądarka: ${header['User-Agent']}</p>
</section>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
