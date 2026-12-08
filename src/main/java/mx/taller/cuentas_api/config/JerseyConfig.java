package mx.taller.cuentas_api.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig {

    @Bean 
    public ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();
        return config;
        
    }
    
}
