package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.BlacklistDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BlacklistMapper {
    List<BlacklistDTO> selectBlacklist();
}
