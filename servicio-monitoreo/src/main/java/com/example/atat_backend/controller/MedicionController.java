package com.example.atat_backend.controller;

import com.example.atat_backend.dto.MedicionDto;
import com.example.atat_backend.service.MedicionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/mediciones")
public class MedicionController {

    private final MedicionService service;

    public MedicionController(MedicionService service) {
        this.service = service;
    }

    @GetMapping
    public List<MedicionDto> listar(@RequestParam(defaultValue = "90") int limite) {
        return service.listarTodas(limite);
    }

    @GetMapping("/{galponId}")
    public List<MedicionDto> porGalpon(@PathVariable String galponId) {
        return service.listarPorGalpon(galponId);
    }
}
