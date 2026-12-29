-- sudo mysql 로 들어가 직접 실행
--   CREATE USER 'boarduser'@'localhost' IDENTIFIED BY '원하는비밀번호';
--   GRANT ALL PRIVILEGES ON board.* TO 'boarduser'@'localhost';

CREATE DATABASE board CHARACTER SET utf8mb4;
USE board;

-- posts가 users를 가리키므로 users를 먼저 만듦
CREATE TABLE users (
  id   BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL,
  age  INT NOT NULL
);

CREATE TABLE posts (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  title        VARCHAR(20) NOT NULL,
  content      TEXT NOT NULL,
  client_token VARCHAR(36) NOT NULL,
  user_id      BIGINT NOT NULL,
  FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 연습용 데이터
INSERT INTO users (name, age) VALUES ('kim', 20), ('lee', 25);
INSERT INTO posts (title, content, client_token, user_id) VALUES
  ('첫 글', '안녕하세요', 'test', 1),
  ('둘째 글', '반가워요', 'test', 1),
  ('lee의 글', '저도요', 'test', 2);
