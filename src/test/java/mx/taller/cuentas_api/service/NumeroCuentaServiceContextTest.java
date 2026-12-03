package mx.taller.cuentas_api.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class NumeroCuentaServiceContextTest {
    private final  NumeroCuentaService service;

    @Autowired 
    NumeroCuentaServiceContextTest(NumeroCuentaService service){
        this.service = service;
    }

    @Test
    void beanExisteYEsImplementacionEsperada(){
        assertNotNull(service);
        assertInstanceOf(NumeroCuentaService.class, service);

    }

    @Test 
    void beanInyectadoDevuelveDiezDigitos(){
        String numero = service.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }

}
