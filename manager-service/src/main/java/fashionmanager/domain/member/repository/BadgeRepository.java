package fashionmanager.domain.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import fashionmanager.domain.member.entity.Badge;


public interface BadgeRepository extends JpaRepository<Badge, Integer> {}