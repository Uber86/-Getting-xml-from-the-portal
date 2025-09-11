package RequestApi.api.service;

import RequestApi.api.dto.XmlFileDto;
import RequestApi.api.model.XmlFile;

import java.io.IOException;

/**
 * Интерфейс сервиса XmlFileServiceImpl
 */
public interface XmlFileService {

    XmlFile saveXmlForUser(Long userId, String xmlContent) throws IOException;
}
