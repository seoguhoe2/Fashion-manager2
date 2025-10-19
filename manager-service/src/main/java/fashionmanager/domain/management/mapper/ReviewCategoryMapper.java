package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.ReviewCategoryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReviewCategoryMapper {
    List<ReviewCategoryDTO> selectAllReviewCategories();
}
