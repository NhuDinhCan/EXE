CREATE DATABASE career_quiz;
USE career_quiz;


CREATE TABLE career (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(255) NOT NULL
);

CREATE TABLE question (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    content NVARCHAR(MAX) NOT NULL
);

CREATE TABLE question_career_weight (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    question_id BIGINT NOT NULL,
    career_id BIGINT NOT NULL,
    weight FLOAT NOT NULL,

    FOREIGN KEY (question_id) REFERENCES question(id),
    FOREIGN KEY (career_id) REFERENCES career(id)
);


CREATE TABLE university (
 id BIGINT PRIMARY KEY IDENTITY(1,1),
 name NVARCHAR(255)
);

CREATE TABLE major (
 id BIGINT PRIMARY KEY IDENTITY(1,1),
 name NVARCHAR(255)
);



CREATE TABLE university_major (
 id BIGINT PRIMARY KEY IDENTITY(1,1),
 university_id BIGINT,
 career_id BIGINT,
 score_required FLOAT,

 FOREIGN KEY (university_id) REFERENCES university(id),
 FOREIGN KEY (career_id) REFERENCES career(id)
);

INSERT INTO career(name) VALUES
(N'Quản trị kinh doanh'),
(N'Kế toán - Kiểm toán'),
(N'Tài chính - Ngân hàng');


INSERT INTO question(content) VALUES
(N'Bạn có trí nhớ tốt'),
(N'Bạn có khả năng giải quyết vấn đề phức tạp'),
(N'Bạn dễ dàng hiểu một khái niệm mới'),
(N'Bạn thường tò mò tìm hiểu khi gặp điều mới lạ'),
(N'Bạn có khả năng tập trung cao'),
(N'Bạn thấy thoải mái khi trò chuyện với người lạ'),
(N'Bạn dễ dàng lắng nghe và thấu hiểu cảm xúc người khác'),
(N'Bạn có khả năng giải thích rõ ràng ý tưởng của mình'),
(N'Bạn tự tin khi nói trước nhiều người'),
(N'Bạn có khả năng thuyết phục người khác'),
(N'Bạn thích hướng dẫn người khác'),
(N'Bạn dễ dàng kết nối và tạo mối quan hệ'),
(N'Bạn thích hoạt động nghệ thuật'),
(N'Bạn có xu hướng tìm ra phương pháp mới'),
(N'Bạn dễ xúc động trước câu chuyện buồn'),
(N'Bạn quan tâm đến thẩm mỹ'),
(N'Bạn thích tìm giải pháp mới và sáng tạo'),
(N'Bạn có sức khỏe tốt'),
(N'Bạn có khả năng kiểm soát cảm xúc'),
(N'Bạn có kiên nhẫn khi làm việc dài'),
(N'Bạn cẩn thận khi làm nhiệm vụ'),
(N'Bạn kiên trì theo đuổi công việc'),
(N'Bạn chịu áp lực và trách nhiệm'),
(N'Bạn đúng giờ trong công việc'),
(N'Bạn suy nghĩ trước khi quyết định'),
(N'Bạn có phản xạ nhanh'),
(N'Bạn thích sửa chữa máy móc'),
(N'Bạn dễ ghi nhớ hướng dẫn'),
(N'Bạn thích bắt tay vào làm hơn lý thuyết'),
(N'Bạn thích công việc tay chân'),
(N'Bạn thích làm việc nhóm'),
(N'Bạn thích môi trường năng động'),
(N'Bạn thích công việc mang lại lợi ích cộng đồng'),
(N'Bạn thích thiên nhiên'),
(N'Bạn thích làm việc nhóm'),
(N'Bạn coi trọng hiệu quả công việc'),
(N'Bạn thích công việc thử thách'),
(N'Bạn thích sáng tạo ý tưởng mới'),
(N'Bạn muốn cân bằng cuộc sống'),
(N'Bạn mong muốn có địa vị trong xã hội');

INSERT INTO question_career_weight(question_id,career_id,weight) VALUES
(1,1,5),(1,2,8),(1,3,7.5),
(2,1,8.5),(2,2,3),(2,3,3),
(3,1,7.5),(3,2,7),(3,3,3),
(4,1,4.5),(4,2,5),(4,3,2),
(5,1,6),(5,2,14),(5,3,10),
(6,1,7),(6,2,3),(6,3,8),
(7,1,5.5),(7,2,1.5),(7,3,6),
(8,1,8),(8,2,6),(8,3,7.5),
(9,1,7),(9,2,3),(9,3,2),
(10,1,7.5),(10,2,3),(10,3,7.5),
(11,1,3),(11,2,6),(11,3,2.5),
(12,1,7),(12,2,2),(12,3,5),
(13,1,1.5),(13,2,1),(13,3,1),
(14,1,6),(14,2,2),(14,3,2),
(15,1,2),(15,2,0),(15,3,2),
(16,1,1),(16,2,2),(16,3,0),
(17,1,7),(17,2,2),(17,3,2),
(18,1,2.5),(18,2,3),(18,3,2.5),
(19,1,7),(19,2,4),(19,3,6.5),
(20,1,4.5),(20,2,13),(20,3,9),
(21,1,6.5),(21,2,13),(21,3,10),
(22,1,8),(22,2,7),(22,3,7.5),
(23,1,8.5),(23,2,7.5),(23,3,8.5),
(24,1,4),(24,2,7),(24,3,6),
(25,1,3),(25,2,2),(25,3,2),
(26,1,2),(26,2,7.5),(26,3,8.5),
(27,1,2),(27,2,12.5),(27,3,13),
(28,1,3),(28,2,8.5),(28,3,5),
(29,1,3),(29,2,4),(29,3,2),
(30,1,1.5),(30,2,1),(30,3,1),
(31,1,2.5),(31,2,7),(31,3,5.5),
(32,1,6),(32,2,4),(32,3,3),
(33,1,3),(33,2,3),(33,3,2),
(34,1,1),(34,2,0),(34,3,0),
(35,1,7),(35,2,4),(35,3,6.5),
(36,1,7.5),(36,2,7.5),(36,3,7),
(37,1,7.5),(37,2,4),(37,3,6),
(38,1,6),(38,2,2),(38,3,5),
(39,1,3),(39,2,3),(39,3,5),
(40,1,7),(40,2,7),(40,3,7.5);


INSERT INTO university(name) VALUES
(N'Đại học Kinh tế Quốc dân'),
(N'Đại học Ngoại thương'),
(N'Đại học Thương mại'),
(N'Học viện Tài chính'),
(N'Đại học Ngân hàng TP.HCM'),
(N'Đại học Kinh tế TP.HCM');


INSERT INTO university_major(university_id, career_id, score_required) VALUES
(1,1,26),
(2,1,27),
(3,1,25),
(6,1,26),

(1,2,26),
(3,2,25),
(4,2,25.5),
(6,2,26),

(1,3,25.5),
(4,3,26),
(5,3,25),
(6,3,26.5);

SELECT * FROM career;
SELECT * FROM question;
SELECT * FROM question_career_weight;
SELECT * FROM university_major;


SELECT u.name, c.name, um.score_required
FROM university_major um
JOIN university u ON u.id = um.university_id
JOIN career c ON c.id = um.career_id
WHERE um.career_id = 2
AND um.score_required <= 26
ORDER BY um.score_required DESC;

DROP TABLE IF EXISTS university_major;
