CREATE DATABASE management_db;
USE management_db;

CREATE TABLE courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration VARCHAR(50),
    fees DECIMAL(10,2) NOT NULL
);

INSERT INTO courses (course_name, duration, fees)
VALUES
('Java Full Stack', '6 Months', 20000),
('Python Programming', '4 Months', 15000),
('Web Development', '5 Months', 12000);

CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    age INT,
    course_id INT,
    FOREIGN KEY (course_id)
    REFERENCES courses(course_id)
);

INSERT INTO students (full_name, email, age, course_id)
VALUES
('Rahul Sharma', 'rahul@gmail.com', 21, 1),
('Amit Patil', 'amit@gmail.com', 22, 1),
('Priya Shah', 'priya@gmail.com', 20, 2),
('Sneha More', 'sneha@gmail.com', 21, 2),
('Rohan Joshi', 'rohan@gmail.com', 23, 3),
('Neha Kulkarni', 'neha@gmail.com', 20, 3);

CREATE TABLE fee_payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_mode VARCHAR(30) NOT NULL,
    FOREIGN KEY (student_id)
    REFERENCES students(student_id)
);

INSERT INTO fee_payments
(student_id, amount, payment_date, payment_mode)
VALUES
(1, 10000, '2026-12-01', 'UPI'),
(1, 5000,  '2026-12-05', 'Cash'),
(2, 12000, '2026-12-02', 'Online'),
(2, 8000,  '2026-12-08', 'UPI'),
(3, 10000, '2026-12-03', 'Cash'),
(3, 5000,  '2026-12-09', 'UPI'),
(4, 7000,  '2026-12-04', 'Cash'),
(4, 3000,  '2026-12-10', 'Online'),
(5, 6000,  '2026-12-06', 'Cash'),
(5, 4000,  '2026-12-11', 'UPI');


SELECT * FROM fee_payments;

SELECT
    s.student_id,
    s.full_name,
    c.fees AS course_fee,
    COALESCE(SUM(fp.amount), 0) AS total_amount_paid,
    c.fees - COALESCE(SUM(fp.amount), 0) AS remaining_balance
FROM students s
INNER JOIN courses c
    ON s.course_id = c.course_id
LEFT JOIN fee_payments fp
    ON s.student_id = fp.student_id
GROUP BY
    s.student_id,
    s.full_name,
    c.fees
ORDER BY s.student_id;

SELECT
    s.student_id,
    s.full_name,
    s.email
FROM students s
LEFT JOIN fee_payments fp
    ON s.student_id = fp.student_id
WHERE fp.payment_id IS NULL;

SELECT
    payment_mode,
    SUM(amount) AS total_collection,
    COUNT(payment_id) AS total_transactions
FROM fee_payments
GROUP BY payment_mode
ORDER BY total_collection DESC;

SELECT
    payment_date,
    SUM(amount) AS total_collection,
    COUNT(payment_id) AS total_transactions
FROM fee_payments
GROUP BY payment_date
ORDER BY payment_date ASC;
