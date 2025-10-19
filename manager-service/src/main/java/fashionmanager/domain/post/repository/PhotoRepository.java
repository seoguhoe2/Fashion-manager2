package fashionmanager.domain.post.repository;

import fashionmanager.domain.post.entity.PhotoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PhotoRepository extends JpaRepository<PhotoEntity, Integer> {
    List<PhotoEntity> findAllByPostNumAndPhotoCategoryNum(int postNum, int photoCategoryNum);
}
