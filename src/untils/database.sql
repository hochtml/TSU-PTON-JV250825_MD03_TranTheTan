CREATE SCHEMA db_degree__management;
USE db_degree__management;
CREATE TABLE degrees (
                         degree_id INT PRIMARY KEY AUTO_INCREMENT,
                         degree_name VARCHAR (150) NOT NULL,
                         emp_id VARCHAR (15) NOT NULL,
                         degree_date DATETIME NOT NULL,
                         school_name VARCHAR(100) NOT NULL,
                         degree_year INT  NOT NULL,
                         degree_classification VARCHAR(20)  NOT NULL
);

-- Procedure thực hiện lấy danh sách tất cả các bằng cấp.
DELIMITER //
CREATE PROCEDURE getALLDegrees()
BEGIN
SELECT * FROM degrees;
END //
DELIMITER ;

-- Procedure thực hiện thêm mới một b bằng cấp
DELIMITER //
CREATE PROCEDURE insertDegrees (
    IN p_degree_name VARCHAR (150),
    p_emp_id VARCHAR (15) ,
    p_degree_date DATETIME,
    p_school_name VARCHAR(100),
    p_degree_year INT,
    p_degree_classification VARCHAR(20)
)
BEGIN
INSERT INTO degrees (degree_name,emp_id,degree_date,school_name,degree_year,degree_classification )
VALUES (p_degree_name,p_emp_id,p_degree_date,p_school_name,p_degree_year,p_degree_classification);
END //
DELIMITER ;

-- Procedure thực hiện lấy thông tin bằng cấp theo emp_id
DELIMITER //
CREATE PROCEDURE getDegreesByEmpId (
    IN p_emp_id VARCHAR (15)
)
BEGIN
SELECT * FROM degrees
WHERE emp_id = p_emp_id;
END //
DELIMITER ;

-- Procedure thực hiện cập nhật thông tin bằng cấp
DELIMITER //
CREATE PROCEDURE updateDgrees (
    IN p_degree_name VARCHAR (150),
    p_emp_id VARCHAR (15) ,
    p_degree_date DATETIME,
    p_school_name VARCHAR(100),
    p_degree_year INT,
    p_degree_classification VARCHAR(20)
)
BEGIN
UPDATE degrees
SET
    degree_name = p_degree_name,
    emp_id = p_emp_id,
    degree_date = p_degree_date,
    school_name = p_school_name,
    degree_year = p_degree_year,
    degree_classification = p_degree_classification
WHERE degree_id = p_degree_id;
END //
DELIMITER ;

-- Procedure thực hiện xóa bằng cấp
DELIMITER //
CREATE PROCEDURE deleteDegrees(
    IN p_degree_id INT
)
BEGIN
DELETE FROM degrees
WHERE degree_id = p_degree_id;
END //
DELIMITER ;

-- Procedure thực hiện tìm kiếm bằng cấp theo degree_name (Tìm gần đúng)
DELIMITER //
CREATE PROCEDURE searchDegreesByName(
    IN p_name INT
)
BEGIN
SELECT * FROM degrees
WHERE degree_name LIKE CONCAT ('%' , p_name , '%');
END //
DELIMITER ;
