package com.klef.fsad.exam.service;

import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService 
{
    private final TransportRepository repo;

    public TransportService(TransportRepository repo) {
        this.repo = repo;
    }

    public Transport addTransport(Transport t) 
    {
        return repo.save(t);
    }

    public void deleteTransport(Long id) 
    {
        repo.deleteById(id);
    }
}
