package com.flowired.controller;

import com.flowired.dto.SignosDTO;
import com.flowired.exception.ModelNotFoundException;
import com.flowired.model.Signos;
import com.flowired.service.IPatientService;
import com.flowired.service.ISignosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

//Acceso solo para ADMIN, ver WebSecurityConfig
@RestController
@RequestMapping("/signos")
@RequiredArgsConstructor
public class SignosController {

    private final ISignosService service;
    private final IPatientService patientService;
    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<List<SignosDTO>> findAll() throws Exception {
        List<SignosDTO> list = service.findAll().stream().map(this::convertToDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SignosDTO> findById(@PathVariable("id") Integer id) throws Exception {
        return ResponseEntity.ok(convertToDto(service.findById(id)));
    }

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody SignosDTO dto) throws Exception {
        dto.setIdSignos(null); //siempre es un registro nuevo
        Signos obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdSignos()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<SignosDTO> update(@PathVariable("id") Integer id, @Valid @RequestBody SignosDTO dto) throws Exception {
        dto.setIdSignos(id);
        Signos obj = service.update(id, convertToEntity(dto));
        return ResponseEntity.ok(convertToDto(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private SignosDTO convertToDto(Signos obj) {
        return modelMapper.map(obj, SignosDTO.class);
    }

    private Signos convertToEntity(SignosDTO dto) throws Exception {
        Integer idPatient = dto.getPatient().getIdPatient();
        if (idPatient == null) {
            throw new ModelNotFoundException("PATIENT ID NOT FOUND: null");
        }
        Signos obj = modelMapper.map(dto, Signos.class);
        obj.setPatient(patientService.findById(idPatient)); //404 si el paciente no existe
        return obj;
    }
}
