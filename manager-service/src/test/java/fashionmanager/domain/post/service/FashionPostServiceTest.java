package fashionmanager.domain.post.service;

import fashionmanager.domain.post.dto.SelectAllFashionPostDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class FashionPostServiceTest {

    @Autowired
    private FashionPostService fashionPostService;

    @DisplayName("패션 게시판 조회 테스트")
    @Test
    void testSelectFashionPost() {
        Assertions.assertDoesNotThrow(
                () -> {
                    List<SelectAllFashionPostDTO> fashionPosts = fashionPostService.getPostList();
                    fashionPosts.forEach(System.out::println);
                }
        );
    }

}