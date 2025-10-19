package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.MessageCategoryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MessageCategoryMapper {
    List<MessageCategoryDTO> selectAllMessageCategories();
}
