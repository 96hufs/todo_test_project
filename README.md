# 할 일(Todo) 웹 앱

Claude 에이전트 사용법을 익히기 위해 만든 학습용 할 일 웹 앱입니다.
Java + Spring Boot로 만들었고, 별도 DB 설치 없이 바로 실행됩니다.

![화면](docs/screenshot.png)

## 기능

- 할 일 추가 (빈 값이나 200자 초과는 오류 메시지 표시)
- 할 일 목록 보기 (미완료 항목이 먼저, 최신순)
- 완료 / 미완료 전환 (동그라미 버튼)
- 삭제 (✕ 버튼)

## 사용 기술

| 구분 | 기술 |
| --- | --- |
| 언어 | Java 21 |
| 프레임워크 | Spring Boot 4.2 (Spring MVC, Spring Data JPA, Validation) |
| 화면 | Thymeleaf (서버에서 HTML을 만들어 보내는 방식) |
| DB | H2 (파일 기반 내장 DB, `./data/` 폴더에 저장) |
| 빌드 | Maven (Maven Wrapper 포함이라 Maven 설치 불필요) |
| 테스트 | JUnit 5, AssertJ, MockMvc |

## 실행 방법

필요한 것은 **JDK 21 이상** 하나뿐입니다. (`java -version`으로 확인)

```bash
# macOS / Linux
./mvnw spring-boot:run

# Windows (PowerShell, 명령 프롬프트 모두)
.\mvnw.cmd spring-boot:run
```

실행 후 브라우저에서 <http://localhost:8080> 을 열면 됩니다.

### DB 내용 직접 보기 (H2 콘솔)

<http://localhost:8080/h2-console> 에 접속해서 아래 값으로 연결하면 `TODO` 테이블을 SQL로 조회할 수 있습니다.

- JDBC URL: `jdbc:h2:file:./data/todo`
- User Name: `sa`
- Password: (비움)

데이터를 처음부터 다시 시작하고 싶으면 앱을 끄고 `data/` 폴더를 지우면 됩니다.

## 테스트 실행

```bash
./mvnw test
```

테스트는 메모리 DB를 쓰므로 실제 데이터(`data/`)에 영향을 주지 않습니다.

## 폴더 구조

```
src/main/java/com/example/todo/
├── TodoApplication.java        # 앱 시작점 (main 메서드)
└── todo/
    ├── Todo.java               # 엔티티: DB 테이블과 1:1로 대응
    ├── TodoRepository.java     # DB 접근 (Spring Data JPA가 구현을 자동 생성)
    ├── TodoService.java        # 비즈니스 로직 + 트랜잭션
    ├── TodoForm.java           # 입력 폼 값과 검증 규칙
    └── TodoController.java     # URL 요청을 받아 화면을 돌려줌
src/main/resources/
├── application.properties      # DB 등 설정
├── templates/todos.html        # 화면 (Thymeleaf 템플릿)
└── static/style.css            # 스타일
src/test/java/...               # 서비스 테스트, 컨트롤러(웹) 테스트
```

요청 흐름: 브라우저 → `TodoController` → `TodoService` → `TodoRepository` → H2 DB

## URL 목록

| 메서드 | URL | 설명 |
| --- | --- | --- |
| GET | `/` | 목록 화면 |
| POST | `/todos` | 할 일 추가 (`title` 파라미터) |
| POST | `/todos/{id}/toggle` | 완료/미완료 전환 |
| POST | `/todos/{id}/delete` | 삭제 |

## 다음에 해볼 만한 것

- 할 일 제목 수정 기능
- 전체 / 미완료 / 완료 필터
- REST API(`@RestController`) 추가 후 JavaScript로 화면 갱신
- MySQL이나 PostgreSQL로 DB 바꾸기
