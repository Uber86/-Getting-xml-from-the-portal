package RequestApi.api.filter;

import org.springframework.scheduling.annotation.Scheduled;

/**
 *
 * @Component
 * @EnableScheduling
 * Класс в разработке
 *
 */
public class XmlPollingScheduler {

    @Scheduled(fixedRate = 30 * 60 * 1000) // каждые 30 минут
    public void pollNewXmlFiles() {

    }
}
