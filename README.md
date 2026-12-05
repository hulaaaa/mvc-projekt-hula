# Kino

Projekt zaliczeniowy – Programowanie aplikacji internetowych MVC
Autor: Dmytro Hula, nr albumu 164497

## Temat
Aplikacja do obsługi małego kina. Pokazuje repertuar (filmy i seanse) i pozwala zarezerwować miejsca na wybrany seans. Pracownik kina dodaje filmy, planuje seanse i przegląda rezerwacje.

## Struktura repozytorium
- czesc1-servlet-jsp – aplikacja Servlet + JSP + JSTL (Tomcat 10.1)
- czesc2-spring-boot – aplikacja Spring Boot + Thymeleaf
- docs – dokumentacja projektu

## Architektura części I (MVC)
- `model` – encje Film i Seans (relacja 1:N), FilmValidator
- `repository` – FilmRepository, SeansRepository (dane w pamięci)
- `listener` – AppInitializer: dane przykładowe przy starcie aplikacji
- `controller` – FilmController (lista, szczegóły, dodawanie), StartServlet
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
- http://localhost:8080/kino/info – informacje o żądaniu
- http://localhost:8080/kino/lifecycle – licznik żądań servletu
