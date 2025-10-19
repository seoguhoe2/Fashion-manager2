package fashionmanager.domain.management.mapper;

import fashionmanager.domain.management.dto.ReportCategoryDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReportCategoryMapper {
    List<ReportCategoryDTO> selectAllReportCategories();
}
