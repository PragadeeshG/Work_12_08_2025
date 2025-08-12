create table if not exists meta_assessment(
assessment_format_account_code bigint not null,
assessment_format_account_name varchar(255) null,
assessment_format_account_desc varchar(255) null,
remarks varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint meta_assessment_pk primary key(assessment_format_account_code));