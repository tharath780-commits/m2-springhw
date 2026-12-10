package kh.edu.istad.m2testapi.repository;

import kh.edu.istad.m2testapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Native SQL Query vs JPQL
    @Query(
            value = """
            SELECT EXISTS(
                SELECT u.id, u.username
                FROM User AS u
                WHERE u.username = ?1
            )
            """,
            nativeQuery = false
    )
    boolean checkUsername(String username);


    /**
     * SELECT EXISTS(
     *     SELECT *
     *     FROM m2_users
     *     WHERE id = '2dddbea3-6799-481a-be05-db67665a8238'
     * );
     */
    boolean existsByUsername(String username);


    // Expected result -> Single -> Optional<SingleObject>
    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    // Expected result -> List
    List<User> findByIsActive(Boolean isActive);

}
