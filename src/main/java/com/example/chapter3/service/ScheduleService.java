package com.example.chapter3.service;

@Service
@RequiredArgsConstructor
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleResponse create(
            ScheduleCreateRequest request) {
        // TODO: 요청 데이터 검증
        // TODO: 일정 객체 생성
        // TODO: 저장 후 응답 DTO 반환
        return null;
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> findAll(String author) {
        // TODO: 작성자 조건 포함 여부에 따른 조회
        // TODO: 수정일 기준 내림차순 정렬
        return null;
    }

    @Transactional(readOnly = true)
    public ScheduleResponse findOne(Long id) {
        // TODO: 고유 식별자로 일정 조회
        return null;
    }

    public void update(
            Long id,
            ScheduleUpdateRequest request) {
        // TODO: 일정 조회
        // TODO: 비밀번호 검증
        // TODO: 제목과 내용 수정
        // TODO: 수정 시간 갱신
    }

    public void delete(Long id, String password) {
        // TODO: 일정 조회
        // TODO: 비밀번호 검증
        // TODO: 일정 삭제
    }
}