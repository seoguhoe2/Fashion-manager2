package fashionmanager.domain.post.mapper;

import fashionmanager.domain.post.dto.Criteria;
import fashionmanager.domain.post.dto.SelectAllReviewPostDTO;
import fashionmanager.domain.post.dto.SelectDetailReviewPostDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReviewPostMapper {
    List<SelectAllReviewPostDTO> findAll();

    SelectDetailReviewPostDTO findById(int postNum);

    List<SelectAllReviewPostDTO> getListWithPaging(Criteria criteria);

    int getTotalCount();
}
