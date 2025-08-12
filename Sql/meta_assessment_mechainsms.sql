create table if not exists meta_assessment_mechainsms(
assessment_format_account_code bigint not null,
image_proctoring varchar(255) null,
video_proctoring varchar(255) null,
cheating_prevention_techs varchar(255) null,
verify_token varchar(255) null,
on_time_updates varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint meta_assessment_mechainsms_pk primary key(assessment_format_account_code));