package fashionmanager.domain.post.repository;

import fashionmanager.domain.post.entity.FashionPostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FashionPostRepository extends JpaRepository<FashionPostEntity, Integer> {
}
