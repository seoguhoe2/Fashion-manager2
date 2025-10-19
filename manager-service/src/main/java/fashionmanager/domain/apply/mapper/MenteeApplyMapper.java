package fashionmanager.domain.apply.mapper;

import fashionmanager.domain.apply.dto.MenteeApplyResponseDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MenteeApplyMapper {

    List<MenteeApplyResponseDTO> selectResultApply(@Param("content") String content,
                                                   @Param("accept") String accept,
                                                   @Param("mentoringPostNum") Integer mentoringPostNum,
                                                   @Param("memberName") String memberName);
}
