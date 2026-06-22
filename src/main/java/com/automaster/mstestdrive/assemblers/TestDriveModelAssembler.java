package com.automaster.mstestdrive.assemblers;

import com.automaster.mstestdrive.controller.TestDriveControllerV2;
import com.automaster.mstestdrive.dto.TestDriveResponseDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class TestDriveModelAssembler implements RepresentationModelAssembler<TestDriveResponseDTO, EntityModel<TestDriveResponseDTO>> {

    @Override
    public EntityModel<TestDriveResponseDTO> toModel(TestDriveResponseDTO testDrive) {
        return EntityModel.of(testDrive,
                linkTo(methodOn(TestDriveControllerV2.class).obtenerTestDrivePorId(testDrive.getId())).withSelfRel(),
                linkTo(methodOn(TestDriveControllerV2.class).listarTestDrives()).withRel("testdrives"));
    }
}
