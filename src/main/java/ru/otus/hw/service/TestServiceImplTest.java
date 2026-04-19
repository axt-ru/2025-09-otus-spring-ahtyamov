package ru.otus.hw.service;

import ru.otus.hw.dao.QuestionDao;
import ru.otus.hw.domain.Answer;
import ru.otus.hw.domain.Question;

import java.util.List;

import static javax.management.Query.times;
import static jdk.internal.org.objectweb.asm.util.CheckClassAdapter.verify;

@ExtendWith(MockitoExtension.class)
class TestServiceImplTest {

    @Mock
    private QuestionDao questionDao;

    private TestService testService;

    @BeforeEach
    void setUp() {
        testService = new TestServiceImpl(questionDao);
    }

    @Test
    void shouldCallDaoAndExecuteTest() {
        // Given
        List<Question> questions = List.of(
                new Question("Test Question", List.of(new Answer("Ans", true)))
        );
        when(questionDao.findAll()).thenReturn(questions);

        // When
        testService.executeTest();

        // Then
        verify(questionDao, times(1)).findAll();
    }

    private org.mockito.stubbing.OngoingStubbing<List<Question>> when(List<Question> all) {
    }
}