package RequestApi.api.config;

import org.springframework.boot.webservices.client.WebServiceTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;
/**
 *@Configuration
 * Класс в разработке
 */
public class SoapClientConfig {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // Укажите пакет с JAXB-классами, сгенерированными из WSDL вашего портала госуслуг
        marshaller.setContextPath("com.example.soapclient.schemas");
        return marshaller;
    }

    @Bean
    public WebServiceTemplate webServiceTemplate(WebServiceTemplateBuilder builder, Jaxb2Marshaller marshaller) {
        return builder
                .setMarshaller(marshaller)
                .setMarshaller(marshaller)
                .build();
    }
}
