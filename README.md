# Kino

Projekt zaliczeniowy – Programowanie aplikacji internetowych MVC
Autor: Dmytro Hula, nr albumu 164497

## Temat
Aplikacja do obsługi małego kina. Pokazuje repertuar filmów i seansów oraz przygotowuje strukturę pod przyszłą rezerwację miejsc. W aktualnym zakresie pracownik kina dodaje, edytuje, wyszukuje i usuwa filmy.

## Struktura repozytorium
- czesc1-servlet-jsp – aplikacja Servlet + JSP + JSTL (Tomcat 10.1)
- czesc2-spring-boot – aplikacja Spring Boot + Thymeleaf
- docs – dokumentacja projektu

## Architektura części I (MVC)
- `model` – encje Film i Seans (relacja 1:N), FilmValidator
- `repository` – FilmRepository, SeansRepository (dane w pamięci)
- `listener` – AppInitializer: dane przykładowe przy starcie aplikacji
- `controller` – FilmController (lista, szczegóły, dodawanie, edycja, usuwanie), StartServlet
- widoki – `WEB-INF/views/films/list.jsp`, `details.jsp`, `form.jsp`

Dane są trzymane w pamięci, więc po restarcie Tomcata dodane filmy znikają.

## Uruchomienie części I
Wymagane: JDK 21, Maven, Tomcat 10.1.

```
cd czesc1-servlet-jsp
mvn clean package
```

Plik `target/kino.war` skopiować do `[tomcat]/webapps`, uruchomić Tomcat (`bin/startup.sh` lub `bin\startup.bat`) i wejść na http://localhost:8080/kino/

Adresy części I:
- http://localhost:8080/kino/ – strona startowa
- http://localhost:8080/kino/start – repertuar seansów (GET) i formularz imienia (POST)
- http://localhost:8080/kino/filmy – lista filmów
- http://localhost:8080/kino/filmy/szczegoly?id=1 – szczegóły filmu z listą seansów
- http://localhost:8080/kino/filmy/add – dodawanie filmu
- http://localhost:8080/kino/filmy/edit?id=1 – edycja filmu (formularz, zapis przez POST)
- http://localhost:8080/kino/filmy/delete – usuwanie filmu wyłącznie przez POST; usuwane są również jego seanse
- http://localhost:8080/kino/info – informacje o żądaniu
- http://localhost:8080/kino/lifecycle – licznik żądań servletu

Lista filmów pod `/filmy` obsługuje wyszukiwanie po tytule lub reżyserze (`q`) oraz filtrowanie po gatunku (`gatunek`). Operacje dodawania, edycji i usuwania korzystają z Post/Redirect/Get. Walidacja formularza odbywa się po stronie serwera, a po błędzie wpisane wartości pozostają w formularzu.

Widoki JSP używają JSTL (`c:out`, `c:forEach`, `c:if`, `c:choose`, `c:url`) i nie zawierają scriptletów ani logiki biznesowej. FilmController przygotowuje dane, a JSP wyłącznie je prezentują.

## Sprawdzenie etapu 5

```bash
cd czesc1-servlet-jsp
mvn clean package
```

Po skopiowaniu `target/kino.war` do Tomcata należy sprawdzić: listę i filtr, szczegóły z seansami, dodanie poprawnego i niepoprawnego filmu, edycję z zachowaniem ID oraz usunięcie filmu. Po usunięciu wejście na jego szczegóły powinno zwrócić 404, a usunięte seanse nie powinny być widoczne w repertuarze.

## Uruchomienie części II

Wymagane: JDK 21 oraz Maven 3.6.3 lub nowszy. Aplikacja używa wbudowanego Tomcata i działa na porcie 8081.

```bash
cd czesc2-spring-boot
mvn clean package
mvn spring-boot:run
```

Adresy części II:
- http://localhost:8081/ – strona startowa renderowana przez Thymeleaf
- http://localhost:8081/api/ping – endpoint REST zwracający JSON

Projekt zawiera startery Spring Web, Thymeleaf, Validation i Spring Boot DevTools. W części II model Film–Seans, repozytoria, serwis i dane przykładowe są ładowane przy starcie aplikacji.

Adresy funkcji części II:
- http://localhost:8081/filmy – lista filmów
- http://localhost:8081/filmy/1 – szczegóły filmu wraz z seansami

Warstwy części II znajdują się w pakietach `controller`, `service`, `model`, `repository` i `config`. Widoki `index.html`, `films/list.html` i `films/details.html` korzystają ze wspólnych fragmentów `templates/fragments/layout.html`.

## Obsługa błędów i testy

Część II ma własny wyjątek `FilmNotFoundException` oraz `GlobalExceptionHandler` oznaczony `@ControllerAdvice`. Brak filmu zwraca stronę `error/404.html` ze statusem HTTP 404, a nieoczekiwany wyjątek jest logowany przez SLF4J i zwraca `error/500.html` ze statusem HTTP 500.

Testy uruchamiają się poleceniem:

```bash
cd czesc2-spring-boot
./mvnw test
```

Testy MockMvc sprawdzają stronę startową i REST, walidację z zachowaniem wartości, stronę 404, Post/Redirect/Get oraz stronę 500. Dane przykładowe są w pamięci i są ładowane ponownie po każdym uruchomieniu aplikacji.

## Przygotowanie ZIP do oddania

ZIP nie powinien zawierać katalogów `target/`, `.idea/` ani `out/`. Przykładowe polecenie z katalogu repozytorium:

```bash
zip -r Nazwisko_Imie_etap09.zip . -x '*/target/*' '*/.idea/*' '*/out/*' '.git/*'
```

Przed oddaniem należy sprawdzić tag `etap-09`, dokumentację DOCX i PDF oraz działanie obu części pod adresami podanymi wyżej.
