package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.PhotoCategoryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PhotoCategoryMapper {
    List<PhotoCategoryDTO> selectAllPhotoCategories();
}
