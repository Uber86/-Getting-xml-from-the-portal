package RequestApi.api.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;

/**
 * Промежуточный класс для передачи из сервиса в ДТО и из ДТО в сервис
 */
public class XmlFileDto {

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

}
