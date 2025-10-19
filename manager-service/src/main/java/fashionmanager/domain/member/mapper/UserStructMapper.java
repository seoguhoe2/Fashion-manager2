package fashionmanager.domain.member.mapper;

import org.mapstruct.Mapper;
import fashionmanager.domain.member.dto.BadgeDTO;
import fashionmanager.domain.member.dto.UserDTO;
import fashionmanager.domain.member.entity.Badge;
import fashionmanager.domain.member.entity.User;

@Mapper(componentModel = "spring")
public interface UserStructMapper {

    UserDTO toDto(User user);
    BadgeDTO toDto(Badge badge);

}