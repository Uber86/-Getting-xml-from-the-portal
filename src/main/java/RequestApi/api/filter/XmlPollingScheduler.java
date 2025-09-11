package RequestApi.api.filter;

import RequestApi.api.service.XmlFileService;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 *
 * @Component
 * @EnableScheduling
 * Класс в разработке
 *
 */
public class XmlPollingScheduler {

    private final XmlFileService xmlFileService;

    public XmlPollingScheduler(XmlFileService xmlFileService) {
        this.xmlFileService = xmlFileService;
    }

    @Scheduled(fixedRate = 30 * 60 * 1000) // каждые 30 минут
    public void pollNewXmlFiles() {

    }
}
