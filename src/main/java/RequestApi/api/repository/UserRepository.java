package RequestApi.api.repository;

import RequestApi.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Репозитории для работы с БД сущности user
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByid(Long userId);
}
