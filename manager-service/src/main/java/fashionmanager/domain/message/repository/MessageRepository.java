package fashionmanager.domain.message.repository;

import fashionmanager.domain.message.entity.Message;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface MessageRepository extends JpaRepository<Message,Integer> {
    @Modifying
    @Query("DELETE FROM Message r WHERE r.messageNum = :num")
    int deleteMessage(@Param("num")int num);
}
