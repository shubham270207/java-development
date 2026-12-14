CREATE DATABASE academy_db5;

USE academy_db5;

CREATE TABLE courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration VARCHAR(50) NOT NULL,
    fees DECIMAL(10,2) NOT NULL
);


-- 3. Create Students Table

CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    age INT,
    course_id INT,

    FOREIGN KEY (course_id)
    REFERENCES courses(course_id)
);


-- 4. Insert Courses

INSERT INTO courses (course_name, duration, fees)
VALUES
('Java Full Stack', '6 Months', 25000),
('Python Programming', '4 Months', 18000),
('Web Development', '5 Months', 22000);


-- 5. Insert Students

INSERT INTO students (full_name, email, age, course_id)
VALUES
('Rahul Sharma', 'rahul@gmail.com', 21, 1),
('Amit Patil', 'amit@gmail.com', 22, 2),
('Priya Singh', 'priya@gmail.com', 20, 3),
('Sneha More', 'sneha@gmail.com', 23, 1),
('Rohan Gupta', 'rohan@gmail.com', 21, 2),
('Neha Joshi', 'neha@gmail.com', 24, 3);

SELECT * FROM students;

SELECT *
FROM students
WHERE email = 'rahul@gmail.com';

SELECT
    students.student_id,
    students.full_name,
    students.email,
    courses.course_name
FROM students
INNER JOIN courses
ON students.course_id = courses.course_id
WHERE courses.course_name = 'Java Full Stack';

SELECT *
FROM students
ORDER BY age ASC;

SELECT
    courses.course_name,
    COUNT(students.student_id) AS total_students
FROM courses
LEFT JOIN students
ON courses.course_id = students.course_id
GROUP BY courses.course_id, courses.course_name;

INSERT INTO students (full_name, email, age, course_id)
VALUES ('Test Student', 'rahul@gmail.com', 22, 1);

INSERT INTO students (full_name, email, age, course_id)
VALUES ('Test Student', 'test@gmail.com', 22, 99);