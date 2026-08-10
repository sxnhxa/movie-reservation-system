# 🎬 Movie Reservation System

<p align="center"><img src="images/demo.png" width="700" alt="실행 화면 — 상영 목록 & 좌석 선택" /></p>

> 실행 화면 — 상영 목록 & 좌석 선택

Kotlin으로 구현한 **콘솔 기반 영화 예매 시스템**입니다.
객체지향 설계 원칙(계층 분리, 책임 분리)을 적용해 도메인·서비스·저장소·정책·UI 계층으로 구조화했습니다.

## 🏛️ 아키텍처 (계층형 구조)
```
src/com/team8/movie/
├── domain/       # 핵심 도메인 모델 (Movie, Screening, Reservation, Member 등)
├── repository/   # 데이터 저장소 인터페이스 + 메모리 구현체
├── service/      # 비즈니스 로직 (예매 command/query, 데이터 초기화)
├── policy/       # 가격·할인 정책 (시간대 할인, 기본 요금 정책)
└── ui/           # 콘솔 UI (메인 메뉴, 색상 출력)
```

## ✨ 설계 포인트
- **인터페이스 기반 저장소** — `Repository` 인터페이스와 `Memory*` 구현을 분리해 확장성 확보
- **정책 분리** — 가격/할인 로직을 `PricingPolicy`·`TimeDiscountPolicy`로 캡슐화
- **CQ 분리** — 예매 기능을 Command(예매/취소)와 Query(조회)로 분리

## 🛠️ Tech Stack
`Kotlin` · `OOP`

## ▶️ 실행 방법
IntelliJ IDEA에서 열고 `ui/MainMenuUI.kt`의 `main` 함수를 실행하세요.

> 한성대학교 객체지향 프로그래밍 팀 프로젝트 (Team 8)
