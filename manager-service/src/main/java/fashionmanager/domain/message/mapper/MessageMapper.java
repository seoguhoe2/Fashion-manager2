package fashionmanager.domain.message.mapper;

import fashionmanager.domain.message.dto.MessageDTO;
import fashionmanager.domain.message.dto.SelectMassageDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessageMapper {
    List<MessageDTO> selectAllMessages();

    List<SelectMassageDTO> selectSenderMessage(@Param("senderId")String senderId);

    List<SelectMassageDTO> selectReceiverMessage(@Param("receiverId")String receiverId);
}
