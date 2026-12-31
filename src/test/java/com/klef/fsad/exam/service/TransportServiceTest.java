package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransportServiceTest {
    private final TransportRepository repo = mock(TransportRepository.class);
    private final TransportService service = new TransportService(repo);

    @Test
    void returnsThePersistedRecord() {
        var input = new Transport();
        var persisted = new Transport();
        when(repo.save(input)).thenReturn(persisted);
        assertSame(persisted, service.addTransport(input));
        verify(repo).save(input);
    }

    @Test
    void deletesOnlyTheRequestedId() {
        service.deleteTransport(42L);
        verify(repo).deleteById(42L);
        verifyNoMoreInteractions(repo);
    }
}
