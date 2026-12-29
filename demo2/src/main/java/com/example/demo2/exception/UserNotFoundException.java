package com.example.demo2.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("사용자를 찾을 수 없습니다. id=" + id);
    }
}
// 예시 복잡한 코드
//package com.example.demo2.exception;
//
//// RuntimeException을 상속해야 throw로 던질 수 있음
//public class UserNotFoundException extends RuntimeException {
//
//    // 상수: 모든 객체가 같이 쓰고 바뀌지 않는 값. 프론트가 에러 종류를 구분하는 용도
//    public static final String CODE = "USER_NOT_FOUND";
//
//    // 못 찾은 id를 따로 보관. 메시지에서 글자로 잘라내지 않아도 됨
//    private final Long id;
//
//    // 생성자 1: id로 찾다가 없을 때 → new UserNotFoundException(99L)
//    public UserNotFoundException(Long id) {
//        super("사용자를 찾을 수 없습니다. id=" + id);   // 부모에게 메시지를 맡김
//        this.id = id;                                    // 내 필드에는 id를 저장
//    }
//
//    // 생성자 2: 이름으로 찾다가 없을 때 → new UserNotFoundException("kim")
//    // 이름은 같고 받는 타입만 다름 = 오버로딩
//    public UserNotFoundException(String name) {
//        super("사용자를 찾을 수 없습니다. name=" + name);
//        this.id = null;                                  // id는 모르니까 비움 (final이라 꼭 넣어야 함)
//    }
//
//    // 보관한 id를 꺼내는 메서드. Handler에서 e.getId()로 사용
//    public Long getId() {
//        return id;
//    }
//}

// 그럼 핸들러는
//@ExceptionHandler(UserNotFoundException.class)
//public ProblemDetail handleUserNotFound(UserNotFoundException e) {
//    ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
//    problem.setProperty("code", UserNotFoundException.CODE);   // 응답에 항목 추가
//    problem.setProperty("userId", e.getId());
//    return problem;
//}

//응답도
//{ "status": 404, "detail": "사용자를 찾을 수 없습니다. id=99", "code": "USER_NOT_FOUND", "userId": 99 }