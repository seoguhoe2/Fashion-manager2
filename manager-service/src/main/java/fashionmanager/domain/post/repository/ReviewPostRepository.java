package fashionmanager.domain.post.repository;

import fashionmanager.domain.post.entity.ReviewPostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewPostRepository extends JpaRepository<ReviewPostEntity, Integer> {
}
