# Commit Plan

잔디를 채우되, 커밋 하나하나가 포트폴리오 설명에 남도록 작은 단위로 진행한다.

## 1주차: 기반 다지기

- 공통 응답 형식 정리
- 전역 예외 처리 확장
- 상품 엔티티와 Repository 추가
- 장바구니 엔티티와 `(cart_id, product_id)` 유니크 제약 추가
- 장바구니 담기 API 구현

## 2주차: 주문 흐름

- 주문서 미리보기 API 구현
- 주문 생성 API 구현
- 주문 상품 스냅샷 저장
- 주문 목록과 상세 조회 구현
- `orderId + memberId` 소유권 검증 적용

## 3주차: 결제 대기와 보상

- Payment READY 생성
- 결제 대기 주문 취소 구현
- 재고 복구와 포인트 복구
- 주문 생성 비관적 락 적용
- 주문 취소 낙관적 락 적용

## 4주차: 면접 포인트 강화

- 포인트 원장 도입
- 전체 환불과 부분 환불 정책 구현
- AOP 기반 요청 로그와 실행 시간 측정
- 동시성 테스트 추가
- 트러블슈팅 문서 정리

## 커밋 메시지 예시

```text
docs: define commerce lab project direction
feat: add product domain model
feat: add cart item quantity policy
feat: create order preview api
feat: reserve stock and point on order creation
test: cover duplicate cancel conflict
refactor: extract payment compensation policy
```

