package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.service.TransportService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TransportControllerTest {
    @Test
    void missingIdIsBadRequestAndDoesNotSave() throws Exception {
        var service = mock(TransportService.class);
        var mvc = MockMvcBuilders.standaloneSetup(new TransportController(service)).build();
        mvc.perform(post("/transport/add").contentType("application/json").content("{}"))
            .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
