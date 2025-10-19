package fashionmanager.domain.post.mapper;

import fashionmanager.domain.post.dto.Criteria;
import fashionmanager.domain.post.dto.SelectAllMentoringPostDTO;
import fashionmanager.domain.post.dto.SelectDetailMentoringPostDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MentoringPostMapper {
    List<SelectAllMentoringPostDTO> findAll();

    SelectDetailMentoringPostDTO findById(int postNum);

    List<SelectAllMentoringPostDTO> getListWithPaging(Criteria criteria);

    int getTotalCount();
}
