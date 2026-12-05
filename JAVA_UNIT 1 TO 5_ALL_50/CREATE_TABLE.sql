CREATE TABLE STUDENT (
    SID NUMBER PRIMARY KEY,
    SNAME VARCHAR2(30),
    AGE NUMBER,
    CITY VARCHAR2(30)
);

-- Optional: check the table structure and its records.
DESC STUDENT;
SELECT * FROM STUDENT;
