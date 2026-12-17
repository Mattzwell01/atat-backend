package com.example.atat_backend.controller;

import com.example.atat_backend.dto.GalponDto;
import com.example.atat_backend.dto.GalponRequest;
import com.example.atat_backend.dto.MedicionDto;
import com.example.atat_backend.dto.UmbralesRequest;
import com.example.atat_backend.service.GalponService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/galpones")
public class GalponController {
    private final GalponService service;

    public GalponController(GalponService service){
        this.service = service;
    }

    @GetMapping
    public List<GalponDto> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public GalponDto obtener(@PathVariable String id){
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GalponDto crear(@Valid @RequestBody GalponRequest request){
        return service.crear(request);
    }

    @PutMapping("/{id}")
    public GalponDto actualizar(@PathVariable String id, @Valid @RequestBody GalponRequest request){
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id){
        service.eliminar(id);
    }

    @PutMapping("/{id}/umbrales")
    public GalponDto actualizarUmbrales(@PathVariable String id,
                                        @Valid @RequestBody UmbralesRequest request) {
        return service.actualizarUmbrales(id, request.umbralAdvertencia(), request.umbralCritico());
    }

    @GetMapping("/{id}/mediciones")
    public List<MedicionDto> listarMediciones(@PathVariable String id){
        return service.listarMediciones(id);
    }
}
