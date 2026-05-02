package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController 
{
    @Autowired
    private TransportService service;

    // POST: Add Transport
    @PostMapping("/add")
    public Transport addTransport(@RequestBody Transport t) 
    {
        if (t.getTransportId() == null) 
        {
            throw new RuntimeException("Transport ID must not be null");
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
