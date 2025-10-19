package fashionmanager.domain.post.mapper;

import fashionmanager.domain.post.dto.Criteria;
import fashionmanager.domain.post.dto.SelectAllFashionPostDTO;
import fashionmanager.domain.post.dto.SelectDetailFashionPostDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FashionPostMapper {


    List<SelectAllFashionPostDTO> findAll();

    SelectDetailFashionPostDTO findById(int postNum);

    List<SelectAllFashionPostDTO> getListWithPaging(Criteria criteria);

    int getTotalCount();

}
