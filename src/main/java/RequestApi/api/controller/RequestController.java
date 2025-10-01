package RequestApi.api.controller;

import RequestApi.api.dto.response.GetRequestResponse;
import RequestApi.api.service.RequestService;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("/api/request")
public class RequestController {

    private final RequestService requestService;

    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping(value = "/parse", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> parseXml(@RequestBody GetRequestResponse dto) {
        String textContent = requestService.extractTextFromRequest(dto);
        return ResponseEntity.ok(textContent);
    }

    @PostMapping(value = "/upload-xml", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> uploadXmlFile(@RequestParam("file") MultipartFile file) {
        try {
            InputStream inputStream = file.getInputStream();

            XmlMapper xmlMapper = new XmlMapper();
            GetRequestResponse dto = xmlMapper.readValue(inputStream, GetRequestResponse.class);

            String textContent = requestService.extractTextFromRequest(dto);
            return ResponseEntity.ok(textContent);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Ошибка обработки XML файла: " + e.getMessage());
        }
    }
}
