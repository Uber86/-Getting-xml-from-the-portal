package RequestApi.api.repository.response;

import RequestApi.api.model.response.FileInfoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileInfoRepository extends JpaRepository<FileInfoModel, Long> {
}
