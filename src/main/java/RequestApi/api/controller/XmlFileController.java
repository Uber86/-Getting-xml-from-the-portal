package RequestApi.api.controller;

import RequestApi.api.service.XmlFileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/xml")
public class XmlFileController {

    public final XmlFileService service;

    public XmlFileController(XmlFileService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> uploadXml(@PathVariable Long userId,
                                            @RequestBody String xmlContent) {
        try {
            service.saveXmlForUser(userId, xmlContent);
            return ResponseEntity.status(HttpStatus.CREATED).body("XML успешно сохранён");
        } catch (IllegalArgumentException | IOException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());

        }

    }
}
