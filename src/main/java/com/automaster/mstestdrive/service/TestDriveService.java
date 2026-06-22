package com.automaster.mstestdrive.service;

import com.automaster.mstestdrive.dto.TestDriveRequestDTO;
import com.automaster.mstestdrive.dto.TestDriveResponseDTO;

import java.util.List;

public interface TestDriveService {
    TestDriveResponseDTO validarVehiculo(Long idVehiculo);
    TestDriveResponseDTO agendarPrueba(TestDriveRequestDTO request);
    TestDriveResponseDTO obtenerPorId(Long id);
    List<TestDriveResponseDTO> listarTodos();
}
