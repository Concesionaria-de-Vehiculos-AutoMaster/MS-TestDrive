package com.automaster.mstestdrive.config;

import com.automaster.mstestdrive.model.TestDrive;
import com.automaster.mstestdrive.repository.TestDriveRepository;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Profile("test")
@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private TestDriveRepository testDriveRepository;

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();

        log.info("Generando datos falsos para TestDrive");

        for (int i = 0; i < 30; i++) {
            TestDrive testDrive = new TestDrive();

            testDrive.setRutCliente(faker.regexify("[0-9]{11}[0-9kK]"));
            testDrive.setIdVehiculo((long) faker.number().numberBetween(1, 100));
            testDrive.setRutVendedor(faker.regexify("[0-9]{11}[0-9kK]"));
            LocalDateTime fechaPrueba = LocalDateTime.now()
                    .plusDays(faker.number().numberBetween(-30, 30))
                    .plusHours(faker.number().numberBetween(0, 8));
            testDrive.setFechaHoraPrueba(fechaPrueba);
            testDrive.setEstado(faker.options().option("PROGRAMADA", "FINALIZADA", "CANCELADA", "EN_CURSO"));

            testDriveRepository.save(testDrive);
        }

        log.info("Datos de prueba de TestDrive generados con éxito");
    }
}
