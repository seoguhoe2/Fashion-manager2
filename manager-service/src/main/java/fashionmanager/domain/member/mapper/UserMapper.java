package fashionmanager.domain.member.mapper;


import org.apache.ibatis.annotations.Mapper;
import fashionmanager.domain.member.dto.UserDTO;

import java.util.List;

@Mapper
public interface UserMapper {
    UserDTO selectUserByNum(int userNum);

    List<UserDTO> selectAllUsers();

}