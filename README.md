# Commerce Lab

Spring 기반 커머스 주문/결제 실험 프로젝트입니다.

이 프로젝트는 단순 CRUD보다 면접에서 설명하기 좋은 주제를 작게 쌓아가기 위한 저장소입니다. 장바구니, 주문 생성, 재고/포인트 선차감, 결제 대기, 결제 성공/실패 보상, 환불, 동시성 제어, AOP 로깅을 단계적으로 구현합니다.

## 왜 이 프로젝트인가

지금까지 학습한 내용과 직접 연결됩니다.

- Spring MVC, Validation, 전역 예외 처리
- JPA 엔티티 모델링과 연관관계
- JWT 인증 이후의 리소스 소유권 검증
- 주문/결제 상태 전이
- 재고와 포인트 정합성
- 낙관적 락과 비관적 락 선택 기준
- AOP 기반 로깅, 성능 측정, 예외 기록
- 테스트 코드와 트러블슈팅 기록

## 핵심 도메인

- `Member`: 사용자, 포인트 잔액
- `Product`: 상품, 가격, 재고
- `Cart`, `CartItem`: 장바구니와 장바구니 상품
- `Order`, `OrderItem`: 주문과 주문 당시 상품 스냅샷
- `Payment`: 결제 대기, 결제 완료, 실패, 환불 상태
- `PointHistory`: 포인트 사용, 복구, 적립, 회수 이력
- `Refund`, `RefundItem`: 전체 환불과 부분 환불 기록

## 첫 번째 목표

1. 장바구니 담기와 조회
2. 주문서 미리보기
3. 주문 생성 시 재고/포인트 선차감
4. 결제 대기 주문 취소 시 재고/포인트 복구
5. 주문 생성은 비관적 락, 주문 취소는 낙관적 락으로 분리

## 커밋 로드맵

- `docs`: 도메인 정책과 ADR 정리
- `feat`: 상품/장바구니 엔티티 추가
- `feat`: 주문 미리보기 API 추가
- `feat`: 주문 생성과 Payment READY 생성
- `feat`: 결제 대기 주문 취소와 보상 처리
- `test`: 재고 초과, 포인트 부족, 중복 취소 테스트
- `refactor`: 공통 응답, 전역 예외, AOP 로깅 정리

## 기술 스택

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Validation
- Spring Security
- H2 Database
- Gradle

현재 저장소에는 Gradle 빌드 파일과 소스 구조를 먼저 세팅해 두었습니다. 이 환경에는 전역 Gradle/Maven이 설치되어 있지 않아서 Gradle Wrapper는 아직 포함하지 않았습니다.

## 실행 준비

Gradle이 설치된 환경에서 다음을 실행해 Wrapper를 추가합니다.

```bash
gradle wrapper
```

그 다음부터는 아래 명령으로 실행합니다.

```bash
./gradlew bootRun
```

Windows PowerShell에서는 다음을 사용합니다.

```powershell
.\gradlew.bat bootRun
```

