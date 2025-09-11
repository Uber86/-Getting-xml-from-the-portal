package RequestApi.api.repository;

import RequestApi.api.model.XmlFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозитории для работы с БД сущности xml
 */
@Repository
public interface XmlFileRepository extends JpaRepository<XmlFile, Long> {
}
