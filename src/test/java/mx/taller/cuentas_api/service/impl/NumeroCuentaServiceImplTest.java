package mx.taller.cuentas_api.service.impl;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new NumeroCuentaServiceImpl();
    }

    //este test es para verrificar que este generando numeros de 10 digitos
    @Test
    void siguienteDevuelveDiezDigitos() {
        String numero = service.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }
    
    @Test
    //este test es para verificar que los numeros generados sean distintos y consecutivos
    void numerosDistintosyConsecutivos(){

        long primerNumero = Long.parseLong(service.siguiente());
        long segundoNumero = Long.parseLong(service.siguiente());

        //verificar que el segundo numero sea mayor que el primero y consecutivo
        assertTrue(segundoNumero - primerNumero == 1);
        //verificar que la diferencia entre el segundo y el primer numero sea 1
        assertEquals(primerNumero + 1, segundoNumero);

    }
    
}