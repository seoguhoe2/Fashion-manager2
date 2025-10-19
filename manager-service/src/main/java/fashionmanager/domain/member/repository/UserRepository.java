package fashionmanager.domain.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fashionmanager.domain.member.entity.User;



public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByUserId(String userId);
    boolean existsByUserEmail(String userEmail);

}