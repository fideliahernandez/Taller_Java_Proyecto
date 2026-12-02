package mx.taller.cuentas_api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;


@Component
@Slf4j
public class InicioRunner implements CommandLineRunner{

    @Override 
    public void run(String... args) throws Exception {      
        System.out.println("Aplicación iniciada correctamente");
        //System.out.println(new PruebaLombok().Probar()); // este sirve para probar que Lombok funciona correctamente
        System.out.println("Aplicación iniciada con Lombok");
        // Código a ejecutar al iniciar la aplicación   
    }
    
}
