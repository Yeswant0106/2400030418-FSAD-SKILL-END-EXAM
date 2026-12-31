package com.klef.fsad.exam.controller;

import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController 
{
    private final TransportService service;

    public TransportController(TransportService service) {
        this.service = service;
    }

    // POST: Add Transport
    @PostMapping("/add")
    public Transport addTransport(@RequestBody Transport t) 
    {
        if (t.getTransportId() == null) 
        {
            throw new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.BAD_REQUEST, "Transport ID must not be null");
        }
        return service.addTransport(t);
    }

    // DELETE: Delete Transport
    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable Long id) 
    {
        service.deleteTransport(id);
        return "Transport deleted successfully";
    }
}
