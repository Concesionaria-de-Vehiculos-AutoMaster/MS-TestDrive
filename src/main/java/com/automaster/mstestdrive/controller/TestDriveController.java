package com.automaster.mstestdrive.controller;

import com.automaster.mstestdrive.dto.TestDriveRequestDTO;
import com.automaster.mstestdrive.dto.TestDriveResponseDTO;
import com.automaster.mstestdrive.service.TestDriveServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/testdrive")
@Tag(name= "TestDrive", description = "Operaciones relacionadas a TestDrive")
public class TestDriveController {

    @Autowired
    private TestDriveServiceImpl testDriveService;

    @PostMapping("/agendar")
    @Operation(summary = "Agendar Testdrive", description = "Agenda una hora para Test drive")
    public ResponseEntity<TestDriveResponseDTO> agendarTestDrive(@Valid @RequestBody TestDriveRequestDTO request) {
        log.info("Petición POST recibida para agendar Test Drive");
        TestDriveResponseDTO response = testDriveService.agendarPrueba(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Testdrive por Id", description = "Encuentra Testdrive por su Id")
    public ResponseEntity<TestDriveResponseDTO> obtenerPorId(@PathVariable Long id) {
        TestDriveResponseDTO response = testDriveService.obtenerPorId(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    @Operation(summary = "Listar Testdrive", description = "Muestra una lista con todos los Testdrive")
    public ResponseEntity<List<TestDriveResponseDTO>> listarTodos() {
        log.info("Petición GET recibida para listar todos los Testdrive");
        List<TestDriveResponseDTO> response = testDriveService.listarTodos();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Testdrive por Id", description = "Elimina cualquier Testdrive por su Id")
    public ResponseEntity<Void> eliminarDocumenatcion(@PathVariable Long id) {
        log.info("Petición DELETE recibida para eliminar Testdrive ID: {}", id);
        testDriveService.eliminarTestDrives(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}