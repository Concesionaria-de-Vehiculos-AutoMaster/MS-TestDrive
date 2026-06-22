package com.automaster.mstestdrive.controller;

import com.automaster.mstestdrive.assemblers.TestDriveModelAssembler;
import com.automaster.mstestdrive.dto.TestDriveResponseDTO;
import com.automaster.mstestdrive.service.TestDriveService;
import com.automaster.mstestdrive.service.TestDriveServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Slf4j
@RestController
@RequestMapping("/api/v2/testdrives")
@Tag(name= "TestDrive", description = "Operaciones relacionadas a TestDrive con HATEOAS")
public class TestDriveControllerV2 {

    @Autowired
    private TestDriveServiceImpl testDriveService;

    @Autowired
    private TestDriveModelAssembler assembler;

    @GetMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Buscar Testdrive por ID (HATEOAS)", description = "Busca una reserva de Test Drive por un Id (HATEOAS)")
    public EntityModel<TestDriveResponseDTO> obtenerTestDrivePorId(@PathVariable Long id) {
        TestDriveResponseDTO testDrive = testDriveService.obtenerPorId(id);
        return assembler.toModel(testDrive);
    }

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Listar Testdrive (HATEOAS)", description = "Muestra una lista con todas las horas reservadas de Test Drive (HATEOAS)")
    public CollectionModel<EntityModel<TestDriveResponseDTO>> listarTestDrives() {
        List<EntityModel<TestDriveResponseDTO>> testDrives = testDriveService.listarTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(testDrives,
                linkTo(methodOn(TestDriveControllerV2.class).listarTestDrives()).withSelfRel());
    }

    @DeleteMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    @Operation(summary = "Eliminar Testdrive por Id", description = "Elimina cualquier Testdrive por su Id (HATEOAS)")
    public EntityModel<TestDriveResponseDTO> eliminarCliente(@PathVariable Long id) {
        log.info("Petición DELETE recibida para eliminar Testdrive ID: {}", id);
        TestDriveResponseDTO testDrive = testDriveService.obtenerPorId(id);
        testDriveService.eliminarTestDrives(id);
        return assembler.toModel(testDrive);
    }
}