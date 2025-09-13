# Order Application

Spring Boot 기반의 주문 관리 시스템입니다.

## 프로젝트 구조

- **패키지**: `com.app.order`
- **Java 버전**: 21
- **Spring Boot 버전**: 3.5.4

## 주요 기능

- 상품 관리
- 장바구니 관리
- 주문 관리
- 결제 관리

## 기술 스택

- Spring Boot 3.5.4
- Spring Data JPA
- QueryDSL
- MySQL
- HikariCP
- Lombok

## 빌드 및 실행

```bash
./gradlew build
./gradlew bootRun
```

## 설정

- 로컬 환경: `application-local.yml`
- 테스트 환경: `application-test.yml`
