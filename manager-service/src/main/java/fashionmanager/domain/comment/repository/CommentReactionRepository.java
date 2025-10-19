package fashionmanager.domain.comment.repository;

import fashionmanager.domain.comment.entity.CommentReaction;
import fashionmanager.domain.comment.entity.CommentReactionId;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentReactionRepository extends JpaRepository<CommentReaction, CommentReactionId> {
    Optional<CommentReaction> findByMemberNumAndCommentNum(Integer memberNum, Integer commentNum);
}