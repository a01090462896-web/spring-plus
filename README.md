# SPRING PLUS

## 프로젝트 소개
CH5 Spring Plus 과제입니다.
코드 개선,JPA 활용, 쿼리 최적화, 인증 및 인가 구조 변경 진행했습니다.

## 과제 구현 내용

### Level 1 - 필수 기능
1. Transactional 오류 수정
- 읽기 전용 트랜잭션에서 할 일 저장이 가능하도록 수정
2. JWT 기능 개선
- 회원가입 시 닉네임 저장 및 JWT에 닉네임 정보 추가
3. 할 일 목록 검색 기능 개선
- JPQL을 활용하여 날씨 및 수정일 범위를 기준으로 조회
4. 테스트 코드 수정
- 할일 단건 조회 실패 테스트의 예상 응답 수정
5. AOP 활용
- 사용자 권한 변경 메서드 실행 전 관리자 접근 로그 기록

### Level 2 - 필수 기능
6. JPA Cascade 활용
- 할 일 생성 시 작성자를 담당자로 자동 등록
7. N+1 문제 해결
- 댓글 목록 조회 시 Fetch Join 적용
8. QueryDSL 활용
- 할 일 단건 조회 쿼리를 JPQL에서 QueryDSL로 변경
9. Spring Security 적용
- 기존 Filter 및 ArgumentResolver 기반의 인증·인가 방식을 Spring Security 기반으로 변경

### Level 3 - 도전 기능

11. Transaction 심화
- REQUIRES_NEW를 활용하여 매니저 등록과 요청 로그 저장을 독립적인 트랜잭션으로 처리
- 매니저 등록 실패 시에도 요청 로그가 저장되도록 구현
12. 실시간 채팅 구현
- WebSocket을 활용하여 익명 사용자 간 실시간 메시지 송수신 구현

## TIL 및 Trouble Shooting
과제를 진행하며 학습한 내용과 문제 해결 과정을 블로그에 정리하였습니다.
- [네이버 블로그](https://blog.naver.com/gustlr252)
- [과제1일차](https://blog.naver.com/gustlr252/224512864505)
- [과제2일차](https://blog.naver.com/gustlr252/224516718955)