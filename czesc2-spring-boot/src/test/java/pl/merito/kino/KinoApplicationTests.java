package pl.merito.kino;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.boot.test.context.SpringBootTest;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class KinoApplicationTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void homePageAndRestEndpointAreAvailable() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"));

        mockMvc.perform(get("/api/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("\"status\":\"ok\"")));
    }

    @Test
    void invalidFilmFormReturnsValidationMessagesAndKeepsValues() throws Exception {
        mockMvc.perform(post("/filmy")
                        .param("tytul", "Testowy tytuł")
                        .param("rezyser", "")
                        .param("rok", "1800")
                        .param("gatunek", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("films/form"))
                .andExpect(content().string(containsString("Testowy tytuł")))
                .andExpect(content().string(containsString("Rok produkcji")));
    }

    @Test
    void missingFilmReturnsCustom404PageAndStatus() throws Exception {
        mockMvc.perform(get("/filmy/99999"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("error/404"))
                .andExpect(content().string(containsString("404")));
    }

    @Test
    void validFilmCreationUsesPostRedirectGet() throws Exception {
        mockMvc.perform(post("/filmy")
                        .param("tytul", "Film testowy")
                        .param("rezyser", "Reżyser testowy")
                        .param("rok", "2025")
                        .param("gatunek", "komedia"))
                .andExpect(status().is3xxRedirection())
                .andExpect(header().string("Location", "/filmy"));
    }

    @Test
    void unexpectedExceptionReturnsCustom500PageAndStatus() throws Exception {
        mockMvc.perform(get("/test/error-500"))
                .andExpect(status().isInternalServerError())
                .andExpect(view().name("error/500"))
                .andExpect(content().string(containsString("500")));
    }

    @TestConfiguration
    static class ErrorProbeConfiguration {
        @Bean
        ErrorProbeController errorProbeController() {
            return new ErrorProbeController();
        }
    }

    @Controller
    static class ErrorProbeController {
        @GetMapping("/test/error-500")
        String fail() {
            throw new IllegalStateException("testowy błąd");
        }
    }
}
