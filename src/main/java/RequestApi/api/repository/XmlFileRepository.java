package RequestApi.api.repository;

import RequestApi.api.model.XmlFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface XmlFileRepository extends JpaRepository<XmlFile, Long> {
}
