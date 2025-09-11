package RequestApi.api.service.Impl;

import RequestApi.api.enums.Status;
import RequestApi.api.exception.UserNotFoundException;
import RequestApi.api.model.User;
import RequestApi.api.model.XmlFile;
import RequestApi.api.repository.UserRepository;
import RequestApi.api.repository.XmlFileRepository;
import RequestApi.api.service.XmlFileService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * Сервис логики для работы с xml файлами
 */
@Service
public class XmlFileServiceImpl implements XmlFileService {

    private final XmlFileRepository xmlFileRepository;
    private final UserRepository userRepository;


    public XmlFileServiceImpl(XmlFileRepository xmlFileRepository, UserRepository userRepository) {
        this.xmlFileRepository = xmlFileRepository;
        this.userRepository = userRepository;
    }

    @Override
    public XmlFile saveXmlForUser(Long userId, String xmlContent) throws IOException {
        User user = userRepository.findByid(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        XmlFile xmlFile = new XmlFile();
        xmlFile.setContent(xmlContent);
        xmlFile.setUser(user);
        xmlFile.setStatus(Status.NEW);
        xmlFile.setReceivedAt(ZonedDateTime.now(ZoneId.of("Europe/Moscow")));

        return xmlFileRepository.save(xmlFile);
    }
}
