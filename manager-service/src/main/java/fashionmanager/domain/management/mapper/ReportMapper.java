package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.ReportDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReportMapper {

    List<ReportDTO> selectReports();
}
