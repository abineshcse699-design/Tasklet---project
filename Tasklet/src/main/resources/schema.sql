CREATE TABLE input_tasklet (
    id NUMBER PRIMARY KEY,
    tran_type VARCHAR2(50),
    status VARCHAR2(50),
    ispublished NUMBER

);

CREATE TABLE output_tasklet (
    id NUMBER,
    trantype VARCHAR2(50),
    status VARCHAR2(50),
    topic VARCHAR2(50),
    kafkaid NUMBER,
    createddt TIMESTAMP,
    updateddt TIMESTAMP

);