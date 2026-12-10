package mx.taller.cuentas_api.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.model.Cuenta;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    void guardarGeneraId() {
        Cuenta guardada = cuentaRepository.save(nuevaCuenta("1000000001"));

        assertNotNull(guardada.getId());
    }

    @Test
    void buscarPorIdLeeLaCuentaPersistida() {
        Cuenta guardada = cuentaRepository.save(nuevaCuenta("1000000002"));
        Long id = guardada.getId();
        entityManager.flush();
        entityManager.clear();

        Cuenta encontrada = cuentaRepository.findById(id).orElseThrow();

        assertEquals("1000000002", encontrada.getNumero());
        assertEquals("Ana López", encontrada.getTitular());
        assertEquals(0, new BigDecimal("100.00").compareTo(encontrada.getSaldo()));
        assertEquals(EstatusCuenta.ACTIVA, encontrada.getEstatus());
    }

    @Test
    void buscarPorNumeroEncuentraExistenteYDevuelveVacioSiNoExiste() {
        cuentaRepository.save(nuevaCuenta("1000000003"));
        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findByNumero("1000000003").isPresent());
        assertTrue(cuentaRepository.findByNumero("9999999999").isEmpty());
    }

    @Test
    void eliminarQuitaLaCuentaPersistida() {
        Cuenta guardada = cuentaRepository.save(nuevaCuenta("1000000004"));
        Long id = guardada.getId();
        entityManager.flush();

        cuentaRepository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findById(id).isEmpty());
    }

    private Cuenta nuevaCuenta(String numero) {
        return new Cuenta(numero, "Ana López", new BigDecimal("100.00"));
    }
}