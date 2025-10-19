package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.HashTagAndPostDTO;
import fashionmanager.domain.management.dto.HashTagDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HashTagMapper {
    List<HashTagDTO> selectHashTags();

    List<HashTagAndPostDTO> selectHashTagsAndPosts();
}
